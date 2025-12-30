package org.yildirimog.springsec.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yildirimog.springsec.dto.*;
import org.yildirimog.springsec.service.AuthService;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request){

        String response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
       LoginResponse response = authService.login(request);
       return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Optional<RefrestTokenResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request){
        Optional<RefrestTokenResponse> response = authService.response(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@AuthenticationPrincipal UserDetails userDetails){
        String response = authService.logout(userDetails.getUsername());
        return ResponseEntity.ok(response);
    }
}
