package com.WorkWave.JobPortal.Controller;

import com.WorkWave.JobPortal.DTO.*;
import com.WorkWave.JobPortal.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
public class AuthController {
    @Autowired
    private AuthService service;

    @PostMapping("signup")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request){
        String response = service.register(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse response = service.login(request);
        return ResponseEntity.ok(response);
    }
}
