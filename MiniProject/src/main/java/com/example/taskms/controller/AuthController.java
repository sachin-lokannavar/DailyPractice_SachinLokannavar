
package com.example.taskms.controller;

import com.example.taskms.dto.AuthRequest;
import com.example.taskms.dto.AuthResponse;
import com.example.taskms.entity.User;
import com.example.taskms.repository.UserRepository;
import com.example.taskms.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthController(UserRepository userRepository,
                          BCryptPasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil,
                          AuthenticationManager authManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authManager = authManager;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        if (req.getRole() == null || (!req.getRole().equals("TEAM_LEAD") && !req.getRole().equals("SD"))) {
            return ResponseEntity.badRequest().body("Role must be TEAM_LEAD or SD");
        }
        User u = new User(req.getUsername(), passwordEncoder.encode(req.getPassword()), req.getRole());
        userRepository.save(u);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        Optional<User> ou = userRepository.findByUsername(req.getUsername());
        if (ou.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
        User u = ou.get();
        String token = jwtUtil.generateToken(u.getUsername(), u.getRole());
        return ResponseEntity.ok(new AuthResponse(token, u.getRole()));
    }
}
