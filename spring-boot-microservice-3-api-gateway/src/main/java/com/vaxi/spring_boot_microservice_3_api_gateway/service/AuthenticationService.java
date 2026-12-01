package com.vaxi.spring_boot_microservice_3_api_gateway.service;

import org.springframework.security.core.AuthenticationException;

import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationRequest;
import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationResponse;

public interface AuthenticationService {

    AuthenticationResponse signIn(AuthenticationRequest request) throws AuthenticationException;
}
