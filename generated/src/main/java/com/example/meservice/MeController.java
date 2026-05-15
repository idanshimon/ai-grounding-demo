package com.example.meservice;

import internal.platform.auth.InternalPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MeController {

    @GetMapping("/me")
    public Map<String, String> me(InternalPrincipal principal) {
        return Map.of("subject", principal.getSubject());
    }
}
