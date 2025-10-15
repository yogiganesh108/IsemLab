package com.klu.hospital.controller;

import com.klu.hospital.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/welcome")
    public String Welcome(){
        return "Welcome To The Web";
    }

//    @PostMapping("/signup")
//    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> request) {
//        String username = request.get("username");
//        String email = request.get("email");
//        String password = request.get("password");
//        return ResponseEntity.ok(userService.registerUser(username, email, password));
//    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        return ResponseEntity.ok(userService.loginUser(username, password));
    }
//    @PostMapping("/signup")
//    public ResponseEntity<String> signupUser(
//            @RequestParam String username,
//            @RequestParam String email,
//            @RequestParam String password) {
//
//        String response = userService.registerUser(username, email, password);
//        return ResponseEntity.ok(response);
//    }
    
    @GetMapping("/signup")
    public ResponseEntity<String> signupUser(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password) {

        String response = userService.registerUser(username, email, password);
        return ResponseEntity.ok(response);
    }
}
