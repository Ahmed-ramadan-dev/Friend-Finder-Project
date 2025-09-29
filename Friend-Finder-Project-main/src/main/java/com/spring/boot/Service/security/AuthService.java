package com.spring.boot.Service.security;

import com.spring.boot.Dto.SignInDto;
import com.spring.boot.Dto.UserSignUpDto;
import com.spring.boot.Vm.JwtToken.TokenResponseVm;
public interface AuthService {

        void signUp(UserSignUpDto userSignUpDto);
        TokenResponseVm login (SignInDto signInDto);
    }
