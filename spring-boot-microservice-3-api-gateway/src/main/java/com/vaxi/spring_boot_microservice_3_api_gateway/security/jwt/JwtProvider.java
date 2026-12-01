package com.vaxi.spring_boot_microservice_3_api_gateway.security.jwt;

import org.springframework.security.core.Authentication;

public interface JwtProvider {

    String generateToken(Authentication authentication);

    String getUsernameFromToken(String token);

    boolean validateToken(String token);
}
