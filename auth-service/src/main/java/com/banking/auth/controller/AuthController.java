
package com.banking.auth.controller;

import com.banking.auth.entity.User;
import com.banking.auth.service.AuthService;
import com.banking.auth.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
	private final AuthService service;
	private final JwtUtil jwt;

	public AuthController(AuthService service, JwtUtil jwt) {
		this.service = service;
		this.jwt = jwt;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User u) {
		return ResponseEntity.ok(service.register(u));
	}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        Optional<User> maybe = service.login(body.get("username"), body.get("password"));
        if (!maybe.isPresent())
            return ResponseEntity.status(401).body(Map.of("error", "invalid"));
        String token = jwt.generate(maybe.get().getUsername());
        return ResponseEntity.ok(Map.of("token", token));
    }


    @GetMapping("/validate")
    public ResponseEntity<?> validate(@RequestHeader("Authorization") String auth) {
        try {
            String token = auth.replace("Bearer ", "");
            Jws<Claims> claims = jwt.parse(token); // explicit type instead of 'var'

            // Create a simple response map
            Map<String, String> response = Collections.singletonMap("sub", claims.getBody().getSubject());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, String> errorResponse = Collections.singletonMap("error", "invalid token");
            return ResponseEntity.status(401).body(errorResponse);
        }
    }
}
