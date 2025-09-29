package com.spring.boot.Service.Impl;

import com.spring.boot.Dto.SignInDto;
import com.spring.boot.Dto.TokenRequestDto;
import com.spring.boot.Dto.UserSignUpDto;
import com.spring.boot.Enums.RoleEnums;
import com.spring.boot.Exception.SystemException;
import com.spring.boot.Mapper.UserMapper;
import com.spring.boot.Model.Role;
import com.spring.boot.Model.User;
import com.spring.boot.Repo.Security.RoleRepo;
import com.spring.boot.Repo.UserRepo;
import com.spring.boot.Service.security.AuthService;
import com.spring.boot.Vm.JwtToken.TokenResponseVm;
import com.spring.boot.config.TokenHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {
        @Autowired
        private UserRepo userRepo;
        @Autowired
        private RoleRepo roleRepo;
        @Autowired
        private @Lazy PasswordEncoder passwordEncoder ;
        @Autowired
        private TokenHandler tokenHandler;

        @Override
        public void signUp(UserSignUpDto userSignUpDto) {


            if (userRepo.findByUsername(userSignUpDto.getUsername()).isPresent()) {
                throw new SystemException("user.Name.already.signedUp", HttpStatus.CONFLICT);
            }

            // تشفير الباسورد قبل الحفظ
            String encodedPassword = passwordEncoder.encode(userSignUpDto.getPassword());

            Role role = roleRepo.findByRoleName(RoleEnums.USER.name()).orElseThrow(
                    () -> new SystemException("role.not.found", HttpStatus.NOT_FOUND)
            );
            User user1 = new User();
            user1.setUsername(userSignUpDto.getUsername());
            user1.setPassword(encodedPassword);
           user1.setName(userSignUpDto.getName());
           user1.setPhotoProfile(userSignUpDto.getPhotoProfile());
           user1.setRole(role);
           userRepo.save(user1);

        }

        @Override
        public TokenResponseVm login(SignInDto signInDto) {

            User user = userRepo.findByUsername(signInDto.getUsername())
                    .orElseThrow(() -> new SystemException("user.name.not.found", HttpStatus.NOT_FOUND));

            if (!passwordEncoder.matches(signInDto.getPassword(), user.getPassword())) {
                throw new SystemException("user.password.not.match", HttpStatus.UNAUTHORIZED);
            }
           TokenRequestDto tokenRequest = UserMapper.USER_MAPPER.toTokenRequestDto(user);

            return new TokenResponseVm(tokenHandler.CreateToken(tokenRequest));
        }
    }


