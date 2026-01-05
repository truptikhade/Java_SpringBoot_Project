package com.sso.appb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/home")
    public Map<String, Object> home(Principal principal) {
        if (principal == null) {
            return Map.of("message", "Not logged in. Please login at App A.");
        }
        return Map.of("message", "Welcome " + principal.getName() + " to App B!");
    }
}
