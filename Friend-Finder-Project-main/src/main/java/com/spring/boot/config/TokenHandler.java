package com.spring.boot.config;


import com.spring.boot.Dto.TokenRequestDto;

import com.spring.boot.Exception.SystemException;
import com.spring.boot.Help.JwtToken;
import com.spring.boot.Mapper.UserMapper;
import com.spring.boot.Model.User;
import com.spring.boot.Repo.UserRepo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
@Component
public class TokenHandler {

        @Autowired
        private UserRepo userRepo;
        private Duration time;
        private JwtParser jwtParser;
        private String secretKey;
        private  Key key;



        public TokenHandler(JwtToken jwtToken) {
            this.time = jwtToken.getTime();
            this.secretKey = jwtToken.getSecret();
            this.key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
            jwtParser = Jwts.parserBuilder().setSigningKey(key).build();

        }
        public String CreateToken(TokenRequestDto tokenRequest) {

            Date issueDate = new Date();
            Date expirationDate = Date.from(issueDate.toInstant().plus(time));
            // إنشاء JwtBuilder جديد لكل توكن
            JwtBuilder jwtBilder = Jwts.builder().signWith(key);

            jwtBilder.setSubject(tokenRequest.getUsername());
            jwtBilder.setIssuedAt(issueDate);
            jwtBilder.setExpiration(expirationDate);
            jwtBilder.claim("Roles",tokenRequest.getRoleDto().getRoleName());
            jwtBilder.claim("id",tokenRequest.getId());
            return jwtBilder.compact();
        }
        public TokenRequestDto validateToken(String token) {

            if (!jwtParser.isSigned(token)) {
                throw new SystemException("token.invalid", HttpStatus.UNAUTHORIZED);
            }

            Claims claims = jwtParser.parseClaimsJws(token).getBody();
            String Username = claims.getSubject();
            Date issueDate = claims.getIssuedAt();
            Date expirationDate = claims.getExpiration();

            User user = userRepo.findByUsername(Username)
                    .orElseThrow(() -> new SystemException("user.not.found", HttpStatus.NOT_FOUND));

            if (expirationDate.before(new Date())) {
                throw new SystemException("token.expired", HttpStatus.UNAUTHORIZED);
            }
            if (!issueDate.before(expirationDate)) {
                throw new SystemException("token.issueDate.invalid", HttpStatus.BAD_REQUEST);
            }

            return UserMapper.USER_MAPPER.toTokenRequestDto(user);
        }
        }






