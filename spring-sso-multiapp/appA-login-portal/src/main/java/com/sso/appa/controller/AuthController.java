package com.sso.appa.controller;

import com.sso.appa.service.RedisSsoService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final RedisSsoService redisSso;

    public AuthController(AuthenticationManager authManager, RedisSsoService redisSso) {
        this.authManager = authManager;
        this.redisSso = redisSso;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password,
                                   HttpServletResponse response) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));
        SecurityContextHolder.getContext().setAuthentication(auth);

        String token = redisSso.issueToken(username, Duration.ofHours(24));
        ResponseCookie cookie = ResponseCookie.from("SSO-TOKEN", token)
                .httpOnly(true)
                .path("/")
                .maxAge(Duration.ofHours(24))
                .domain("localhost")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return ResponseEntity.ok(Map.of("message", "Logged in", "token", token));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@CookieValue(value = "SSO-TOKEN", required = false) String token) {
        if (token != null) {
            redisSso.revoke(token);
        }
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }
}
