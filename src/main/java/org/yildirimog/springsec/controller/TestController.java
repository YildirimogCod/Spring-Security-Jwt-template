package org.yildirimog.springsec.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {
    @GetMapping("/public")
    public ResponseEntity<String> publicEndpoint(){
        return ResponseEntity.ok("success! ");
    }
    @GetMapping("/protected")
    public ResponseEntity<String> protectedEndpoint(){
        return ResponseEntity.ok("success! ");
    }
    @GetMapping("/user")
    public ResponseEntity<String> userEndpoint(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return ResponseEntity.ok("success! " + username);
    }
}
