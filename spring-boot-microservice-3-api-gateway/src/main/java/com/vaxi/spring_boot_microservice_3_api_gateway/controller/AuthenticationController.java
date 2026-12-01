package com.vaxi.spring_boot_microservice_3_api_gateway.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationRequest;
import com.vaxi.spring_boot_microservice_3_api_gateway.dto.AuthenticationResponse;
import com.vaxi.spring_boot_microservice_3_api_gateway.dto.SignUpRequest;
import com.vaxi.spring_boot_microservice_3_api_gateway.dto.UserProfileResponse;
import com.vaxi.spring_boot_microservice_3_api_gateway.model.User;
import com.vaxi.spring_boot_microservice_3_api_gateway.service.AuthenticationService;
import com.vaxi.spring_boot_microservice_3_api_gateway.service.AuthorizationService;
import com.vaxi.spring_boot_microservice_3_api_gateway.service.UserService;

@RestController
@RequestMapping("/api/authentication")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final AuthorizationService authorizationService;
    private final UserService userService;

    public AuthenticationController(AuthenticationService authenticationService,
                                    AuthorizationService authorizationService,
                                    UserService userService) {
        this.authenticationService = authenticationService;
        this.authorizationService = authorizationService;
        this.userService = userService;
    }

    @PostMapping("/sign-in")
    public ResponseEntity<AuthenticationResponse> signIn(@RequestBody AuthenticationRequest request) {
        if (request.username() == null || request.username().isBlank()
                || request.password() == null || request.password().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            return ResponseEntity.ok(authenticationService.signIn(request));
        } catch (AuthenticationException exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/sign-up")
    public ResponseEntity<String> signUp(@RequestBody SignUpRequest request) {
        if (request.username() == null || request.username().isBlank()
                || request.password() == null || request.password().isBlank()
                || request.nombre() == null || request.nombre().isBlank()) {
            return ResponseEntity.badRequest().body("Usuario, contraseña y nombre son obligatorios");
        }

        if (userService.findByUsername(request.username()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El usuario ya existe");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setPassword(request.password());
        user.setNombre(request.nombre());

        try {
            userService.saveUser(user);
        } catch (DataIntegrityViolationException exception) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El usuario ya existe");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario registrado");
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> me(Authentication authentication) {
        return ResponseEntity.ok(new UserProfileResponse(authentication.getName(),
                authorizationService.getPrimaryRole(authentication)));
    }
}
