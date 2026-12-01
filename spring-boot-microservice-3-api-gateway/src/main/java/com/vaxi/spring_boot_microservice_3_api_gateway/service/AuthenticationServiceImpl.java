package com.vaxi.spring_boot_microservice_3_api_gateway.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationRequest;
import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationResponse;
import com.vaxi.spring_boot_microservice_3_api_gateway.security.jwt.JwtProvider;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;
    private final AuthorizationService authorizationService;

    public AuthenticationServiceImpl(AuthenticationManager authenticationManager,
                                     JwtProvider jwtProvider,
                                     AuthorizationService authorizationService) {
        this.authenticationManager = authenticationManager;
        this.jwtProvider = jwtProvider;
        this.authorizationService = authorizationService;
    }

    @Override
    public AuthenticationResponse signIn(AuthenticationRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        String token = jwtProvider.generateToken(authentication);

        return new AuthenticationResponse(token, authentication.getName(),
                authorizationService.getPrimaryRole(authentication));
    }
}
