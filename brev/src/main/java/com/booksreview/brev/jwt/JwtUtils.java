package com.booksreview.brev.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.io.Serializable;
import java.security.Key;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

@Component
@Slf4j
public class JwtUtils implements Serializable {
   private static final long serialVersionUID = 342414840687873249L;

   @Value("${app.jwt.secret}") private String jwtSecret;
   @Value("${app.jwt.expiration-ms}") private Long jwtExpiresInMs;

   public String getJwtDetailsFromHeader(HttpServletRequest request) {
       String bearerToken = request.getHeader("Authorization");
       log.info("JwtUtil.getJwtDetailsFromHeader -> Bearer Token: {}", bearerToken);
       if(bearerToken != null && bearerToken.startsWith("Bearer ")) {
           return bearerToken.substring(7);
       } else {
           return null;
       }

   }

   private Key getSigningKey() {
       byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
       return Keys.hmacShaKeyFor(keyBytes);
   }

   public String generateTokenJwt(String username){
       ZonedDateTime now = ZonedDateTime.now(ZoneId.of("Asia/Jakarta"));
       Date issuedAt = Date.from(now.toInstant());
       Date expiredAt = Date.from(now.toInstant().plusMillis(jwtExpiresInMs));
       return Jwts.builder()
               .subject(username)
               .expiration(expiredAt)
               .issuedAt(issuedAt)
               .signWith(getSigningKey())
               .compact();
   }

   public Date extractExpiredJwt(String jwtToken){
       return Jwts.parser()
               .verifyWith((SecretKey) getSigningKey())
               .build()
               .parseSignedClaims(jwtToken)
               .getPayload()
               .getExpiration();
   }

   public String extractUsername(String jwtToken){
       return Jwts.parser()
               .verifyWith((SecretKey) getSigningKey())
               .build()
               .parseSignedClaims(jwtToken)
               .getPayload()
               .getSubject();
   }

   public boolean isTokenValid(String jwtToken){
       try {
           log.info("Validating JWT Token = {}", jwtToken);
           Jwts.parser()
                   .verifyWith((SecretKey) getSigningKey())
                   .build()
                   .parseSignedClaims(jwtToken);
           return true;
       } catch (ExpiredJwtException expjwt) {
           log.error("JWT Token {} is EXPIRED", jwtToken);
       } catch (UnsupportedJwtException uspjwt) {
           log.error("JWT Token {} is NOT SUPPORTED", jwtToken);
       } catch (MalformedJwtException malfjwt) {
           log.error("JWT Token {} is INVALID", jwtToken);
       } catch (IllegalArgumentException ex) {
           log.error("JWT claim is Empty");
       }
       return false;
   }
}
