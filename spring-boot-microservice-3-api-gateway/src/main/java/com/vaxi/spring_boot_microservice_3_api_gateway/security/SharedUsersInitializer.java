package com.vaxi.spring_boot_microservice_3_api_gateway.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.vaxi.spring_boot_microservice_3_api_gateway.model.Role;
import com.vaxi.spring_boot_microservice_3_api_gateway.model.User;
import com.vaxi.spring_boot_microservice_3_api_gateway.service.UserService;

@Component
public class SharedUsersInitializer implements CommandLineRunner {

    private final UserService userService;
    private final String adminUsername;
    private final String adminPassword;
    private final String devUsername;
    private final String devPassword;

    public SharedUsersInitializer(UserService userService,
                                  @Value("${app.security.admin.username}") String adminUsername,
                                  @Value("${app.security.admin.password}") String adminPassword,
                                  @Value("${app.security.dev.username}") String devUsername,
                                  @Value("${app.security.dev.password}") String devPassword) {
        this.userService = userService;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
        this.devUsername = devUsername;
        this.devPassword = devPassword;
    }

    @Override
    public void run(String... args) {
        createUserIfMissing(adminUsername, adminPassword, "Administrador", Role.ADMIN);
        createUserIfMissing(devUsername, devPassword, "Desarrollador", Role.USER);
    }

    private void createUserIfMissing(String username, String password, String nombre, Role role) {
        if (userService.findByUsername(username).isPresent()) {
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setNombre(nombre);
        userService.saveUser(user);

        if (role != Role.USER) {
            userService.changeRole(role, username);
        }
    }
}
