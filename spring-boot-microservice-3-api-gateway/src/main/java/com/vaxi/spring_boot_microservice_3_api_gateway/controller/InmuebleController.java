package com.vaxi.spring_boot_microservice_3_api_gateway.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vaxi.spring_boot_microservice_3_api_gateway.request.InmuebleServiceRequest;

@RestController 
@RequestMapping("/gateway/inmuebles")
public class InmuebleController {

    private final InmuebleServiceRequest inmuebleServiceRequest;
    
    public InmuebleController(InmuebleServiceRequest inmuebleServiceRequest) {
        this.inmuebleServiceRequest = inmuebleServiceRequest;
    }

    @PostMapping
    public ResponseEntity<?> saveInmueble(@RequestBody Object inmueble){
        return new ResponseEntity<>(inmuebleServiceRequest.saveInmueble(inmueble), HttpStatus.CREATED);
    }

    @GetMapping({"", "/all"})
    public ResponseEntity<List<Object>> getAllInmuebles() {
        return ResponseEntity.ok(inmuebleServiceRequest.getAllInmuebles());
    }

    @DeleteMapping("/{inmuebleId}")
    public ResponseEntity<?> deleteInmueble(@PathVariable("inmuebleId") Long inmuebleId){
        inmuebleServiceRequest.deleteInmueble(inmuebleId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
