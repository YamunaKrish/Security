package com.Security.Security.Controller;


import com.Security.Security.DTO.LoginRequestDto;
import com.Security.Security.DTO.UserRequestDto;
import com.Security.Security.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> createUser(@RequestBody LoginRequestDto loginRequestDto) {
        try {
            String token = authService.generateToken(loginRequestDto);
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<String> createUser(@RequestBody UserRequestDto userRequestDto){
        try {
            authService.register(userRequestDto);
            return ResponseEntity.ok("user registered successfully");
        }
        catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



}
