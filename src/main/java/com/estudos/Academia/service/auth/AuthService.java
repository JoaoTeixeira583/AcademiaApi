package com.estudos.Academia.service.auth;

import com.estudos.Academia.config.TokenProvider;
import com.estudos.Academia.dto.auth.LoginRequestDto;
import com.estudos.Academia.dto.auth.LoginResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final TokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;

    public LoginResponseDto login(LoginRequestDto loginRequestDto){
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(), loginRequestDto.getSenha())
            );

            String token = tokenProvider.generateToken(authentication);

            return LoginResponseDto.builder()
                    // colocar o token
                    .accessToken(token)
                    // mostra o tipo do token
                    .tokenType("Bearer")
                    .build();
    }
}
