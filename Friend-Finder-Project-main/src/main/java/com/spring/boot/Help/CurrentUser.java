package com.spring.boot.Help;

import com.spring.boot.Dto.TokenRequestDto;
import com.spring.boot.Dto.UserCurrentDto;
import com.spring.boot.Exception.SystemException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUser {
    public TokenRequestDto getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new SystemException("User.not.authenticated", HttpStatus.UNAUTHORIZED);}
        TokenRequestDto tokenRequestDto = (TokenRequestDto) authentication.getPrincipal();
            return tokenRequestDto;


    }
}
