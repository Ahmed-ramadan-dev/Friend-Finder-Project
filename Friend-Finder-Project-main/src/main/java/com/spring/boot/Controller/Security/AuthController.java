package com.spring.boot.Controller.Security;

import com.spring.boot.Dto.SignInDto;
import com.spring.boot.Dto.UserSignUpDto;
import com.spring.boot.Service.security.AuthService;
import com.spring.boot.Vm.JwtToken.TokenResponseVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication API", description = "APIs for user authentication and registration")
public class AuthController {

        @Autowired
        private AuthService authService;


        @PostMapping("/sign-up")
        @SecurityRequirements
        @Operation(summary = "User sign-up", description = "Authenticates a user")
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "sign-up successful"),

        })

        public ResponseEntity<String> signUp(@RequestBody @Valid UserSignUpDto userSignUpDto) {
            authService.signUp(userSignUpDto);
            return ResponseEntity.created(URI.create("/auth/sign-up"))
                    .body("Sign Up Successful");

        }
        @PostMapping("/login")
        @SecurityRequirements
        @Operation(summary = "User Login", description = "Authenticates a user")
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Login successful"),
                @ApiResponse(responseCode = "401", description = "Incorrect password"),
                @ApiResponse(responseCode = "404", description = "User not found")
        })
        public ResponseEntity<TokenResponseVm> login(@RequestBody @Valid SignInDto signInDto) {
            authService.login(signInDto);
            return ResponseEntity.ok( authService.login(signInDto));
        }
    }


