package com.ebms.energy_bill_system.Controller;


import com.ebms.energy_bill_system.Repository.UserRepository;
import com.ebms.energy_bill_system.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class Usercontroller {

    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody User user) {
        user.setRole("USER");
        userRepository.save(user);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        response.put("meterNumber", user.getMeterNumber());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String password = loginData.get("password");

        Optional<User> user = userRepository.findByEmail(email);

        Map<String, String> response = new HashMap<>();
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            response.put("message", "Login successfully");
            response.put("role", user.get().getRole());
            response.put("meterNumber", user.get().getMeterNumber());
        } else{
            response.put("message", "Invalid credentials");
        }
        return ResponseEntity.ok(response);

    }
}
