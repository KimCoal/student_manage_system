package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.DeleteStdReqDto;
import com.korit.spring_boot_mini.dto.ModifyPasswordReqDto;
import com.korit.spring_boot_mini.security.model.Principal;
import com.korit.spring_boot_mini.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account/admin")
@RequiredArgsConstructor
public class AdminAccountController {
    private final AccountService accountService;

    @PostMapping("/mod/password")
    public ResponseEntity<?> modifyPassword(@RequestBody ModifyPasswordReqDto modifyPasswordReqDto,
                                            @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(accountService.modifyPassword(modifyPasswordReqDto, principal));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteStudent(@RequestBody DeleteStdReqDto deleteStdReqDto,
                                            @AuthenticationPrincipal Principal principal) {
        String adminUsername = principal.getUsername();
        return ResponseEntity.ok(accountService.deleteStd(deleteStdReqDto, adminUsername));
    }
}
