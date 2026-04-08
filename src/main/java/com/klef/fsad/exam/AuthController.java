package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> handleAuthAction(@RequestBody AuthRequest request) {
        if ("login".equalsIgnoreCase(request.getAction())) {
            Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
            if (userOpt.isPresent() && userOpt.get().getPassword().equals(request.getPassword())) {
                User user = userOpt.get();
                user.setPassword(null); // hide password in response
                return ResponseEntity.ok(user);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Invalid email or password");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
            }
        } else if ("register".equalsIgnoreCase(request.getAction())) {
            Optional<User> existing = userRepository.findByEmail(request.getEmail());
            if (existing.isPresent()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Email already exists");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
            }
            User newUser = new User();
            newUser.setName(request.getName());
            newUser.setEmail(request.getEmail());
            newUser.setPassword(request.getPassword()); // Storing raw password for prototype purposes
            newUser.setRole(request.getRole() != null ? request.getRole() : "student");
            
            User savedUser = userRepository.save(newUser);
            savedUser.setPassword(null); // hide password in response
            return ResponseEntity.ok(savedUser);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid action");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
}
