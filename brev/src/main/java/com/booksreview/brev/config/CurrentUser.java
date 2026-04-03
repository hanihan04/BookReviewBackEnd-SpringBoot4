package com.booksreview.brev.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Slf4j
public class CurrentUser {

    public String currentUsername(){
        log.info("CurrentUser.currentUsername == "+SecurityContextHolder.getContext().getAuthentication().getName());
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    public String currentRole(){
        List<String> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream()
                .map(role -> role.getAuthority())
                .collect(Collectors.toList());
        log.info("CurrentUser.currentRole == "+roles.get(0));
        return roles.get(0);
    }

    public Boolean isEqualsToCurrentUsername(String username){
        String currentUsername = currentUsername();
        log.info("CurrentUser.isEqualsToCurrentUsername == "+currentUsername.equals(username));
        return currentUsername.equals(username);
    }

    public Boolean isRoleAdmin(){
        String role = currentRole();
        log.info("CurrentUser.isRoleAdmin == "+role.equals("ADMIN"));
        return role.equals("ADMIN");
    }

}
