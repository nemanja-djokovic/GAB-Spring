package com.example.ucenje.ucenje.controller;

import com.example.ucenje.ucenje.DTO.Auth.LoginDTO;
import com.example.ucenje.ucenje.DTO.Auth.RegisterRequest;
import com.example.ucenje.ucenje.DTO.HTTPResponse.ApiResponse;
import com.example.ucenje.ucenje.service.AuthService;
import com.example.ucenje.ucenje.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    public AuthController(AuthService authService,UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/login")
    @PreAuthorize("isAnonymous()")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody LoginDTO req){
        return authService.authenticate(req.getEmail(), req.getPassword())
                .map(token -> ResponseEntity.ok(ApiResponse.ok((token))))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.bad("bad request")));


    }

    @PostMapping("/register")
    @PreAuthorize("isAnonymous()")
    public ResponseEntity<ApiResponse<Void>> register(@Valid @RequestBody RegisterRequest req) {
        userService.register(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(null));
    }
}
