package com.vaxi.spring_boot_microservice_3_api_gateway.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vaxi.spring_boot_microservice_3_api_gateway.request.CompraServiceRequest;
import com.vaxi.spring_boot_microservice_3_api_gateway.security.UserPrincipal;

@RestController
@RequestMapping("gateway/compra")
public class CompraController {

    private final CompraServiceRequest compraServiceRequest;

    public CompraController (CompraServiceRequest compraServiceRequest) {
        this.compraServiceRequest = compraServiceRequest;
    }

    @PostMapping
    public ResponseEntity<?> saveCompra(@RequestBody Map<String, Object> compra,
                                        @AuthenticationPrincipal UserPrincipal userPrincipal) {
        compra.put("userId", userPrincipal.getId());
        return new ResponseEntity<>(compraServiceRequest.saveCompra(compra), HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<?> getAllComprasOfUser(@AuthenticationPrincipal UserPrincipal userPrincipal){
        return ResponseEntity.ok(compraServiceRequest.getAllComprasOfUser(userPrincipal.getId()));
    }

}
