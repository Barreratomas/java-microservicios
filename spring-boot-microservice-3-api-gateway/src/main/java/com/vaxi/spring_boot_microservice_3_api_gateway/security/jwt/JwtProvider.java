package com.vaxi.spring_boot_microservice_3_api_gateway.security.jwt;

import org.springframework.security.core.Authentication;

import com.vaxi.spring_boot_microservice_3_api_gateway.model.User;

public interface JwtProvider {

    String generateToken(Authentication authentication);

    String generateToken(User user);

    String getUsernameFromToken(String token);

    boolean validateToken(String token);
}
