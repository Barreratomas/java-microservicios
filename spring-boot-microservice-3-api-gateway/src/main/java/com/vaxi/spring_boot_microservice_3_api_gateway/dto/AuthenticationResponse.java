package com.vaxi.spring_boot_microservice_3_api_gateway.dto;

public record AuthenticationResponse(String token, String username, String role) {
}
