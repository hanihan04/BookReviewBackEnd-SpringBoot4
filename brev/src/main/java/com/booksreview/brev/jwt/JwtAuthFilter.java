package com.booksreview.brev.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {
   @Autowired private JwtUtils jwtUtils;
   @Autowired private UserDetailsService userDetailsService;

   @Override
   protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain
   ) throws ServletException, IOException {
//       log.info("Call auth token filter for URL == ", request.getRequestURI());

       //get token JWT from header
       String jwtToken = jwtUtils.getJwtDetailsFromHeader(request);

       //validate Token JWT
       if(jwtToken != null && jwtUtils.isTokenValid(jwtToken)) {
           //get username
           String username = jwtUtils.extractUsername(jwtToken);
//           log.info("username == ", username);

           //get userDetails object loaded by username
           UserDetails userDetails = userDetailsService.loadUserByUsername(username);
           log.info("role == ", userDetails.getAuthorities());

           //manually set authentication token in the req context
           UsernamePasswordAuthenticationToken userPassAuthToken
                   = new UsernamePasswordAuthenticationToken(
                           userDetails, null, userDetails.getAuthorities()
           );
           userPassAuthToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

           //User is authenticated and set in the context.
           SecurityContextHolder.getContext()
                   .setAuthentication(userPassAuthToken);
       } else {
           log.info("JWT token is INVALID.");
       }

       filterChain.doFilter(request, response);
   }
}
