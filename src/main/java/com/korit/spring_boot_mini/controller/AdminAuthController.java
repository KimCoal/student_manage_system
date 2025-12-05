package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.SigninReqDto;
import com.korit.spring_boot_mini.dto.SignupReqDto;
import com.korit.spring_boot_mini.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/admin")
@RequiredArgsConstructor
public class AdminAuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupReqDto signupReqDto) {
        return ResponseEntity.ok(authService.adminSignup(signupReqDto));
    }
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninReqDto signInReqDto) {
        return ResponseEntity.ok(authService.signin(signInReqDto));
    }
}
