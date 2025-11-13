package com.saborgourmet.app.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class SessionController {

    @GetMapping("/api/session")
    public Map<String, Object> session(Authentication auth) {
        Map<String, Object> res = new HashMap<>();
        boolean authenticated = auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken);
        res.put("authenticated", authenticated);
        if (authenticated) {
            res.put("username", auth.getName());
            String role = auth.getAuthorities().stream()
                    .findFirst()
                    .map(a -> a.getAuthority().replace("ROLE_", ""))
                    .orElse(null);
            res.put("role", role);
        }
        return res;
    }
}