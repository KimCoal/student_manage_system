package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.ModifyPasswordReqDto;
import com.korit.spring_boot_mini.security.model.Principal;
import com.korit.spring_boot_mini.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account/std")
@RequiredArgsConstructor
public class StudentAccountController {
    private final AccountService accountService;

    @PostMapping("/mod/password")
    public ResponseEntity<?> modifyPassword(@RequestBody ModifyPasswordReqDto modifyPasswordReqDto,
                                            @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(accountService.modifyPassword(modifyPasswordReqDto, principal));
    }

}
