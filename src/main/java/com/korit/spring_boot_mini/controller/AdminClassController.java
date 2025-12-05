package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.AddClassReqDto;
import com.korit.spring_boot_mini.dto.DeleteClassReqDto;
import com.korit.spring_boot_mini.dto.DeleteStdReqDto;
import com.korit.spring_boot_mini.security.model.Principal;
import com.korit.spring_boot_mini.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/class/admin")
@RequiredArgsConstructor
public class AdminClassController {
    private final ClassService classService;

    @GetMapping("/list/all")
    public ResponseEntity<?> getAllClass (@AuthenticationPrincipal Principal principal) {
        String adminUsername = principal.getUsername();
        return ResponseEntity.ok(classService.getALlClass(adminUsername));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addClass (@RequestBody AddClassReqDto addClassReqDto,
                                       @AuthenticationPrincipal Principal principal) {
        String adminUsername = principal.getUsername();
        return ResponseEntity.ok(classService.addClass(addClassReqDto, adminUsername));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteStudent(@RequestBody DeleteClassReqDto deleteClassReqDto,
                                           @AuthenticationPrincipal Principal principal) {
        String adminUsername = principal.getUsername();
        return ResponseEntity.ok(classService.deleteClass(deleteClassReqDto, adminUsername));
    }

}
