package com.vaxi.spring_boot_microservice_3_api_gateway.service;

import org.springframework.security.core.Authentication;

public interface AuthorizationService {

    String getPrimaryRole(Authentication authentication);

    boolean hasRole(Authentication authentication, String role);

    boolean hasAnyRole(Authentication authentication, String... roles);

    void checkRole(Authentication authentication, String role);
}
