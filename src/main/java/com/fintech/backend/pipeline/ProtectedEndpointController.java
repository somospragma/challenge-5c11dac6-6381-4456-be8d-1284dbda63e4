package com.fintech.backend.pipeline;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProtectedEndpointController {

    @GetMapping("/api/protected")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String protectedEndpoint() {
        return "Acceso concedido";
    }
}