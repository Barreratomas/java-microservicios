package com.vaxi.spring_boot_microservice_3_api_gateway.service;

import java.util.Arrays;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import com.vaxi.spring_boot_microservice_3_api_gateway.utils.SecurityUtils;

@Service
public class AuthorizationServiceImpl implements AuthorizationService {

    @Override
    public String getPrimaryRole(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("");
    }

    @Override
    public boolean hasRole(Authentication authentication, String role) {
        String authority = toAuthority(role);
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authority::equals);
    }

    @Override
    public boolean hasAnyRole(Authentication authentication, String... roles) {
        return Arrays.stream(roles).anyMatch(role -> hasRole(authentication, role));
    }

    @Override
    public void checkRole(Authentication authentication, String role) {
        if (!hasRole(authentication, role)) {
            throw new AccessDeniedException("No tiene el rol requerido: " + role);
        }
    }

    private String toAuthority(String role) {
        return role.startsWith(SecurityUtils.ROLE_PREFIX) ? role : SecurityUtils.ROLE_PREFIX + role;
    }
}
