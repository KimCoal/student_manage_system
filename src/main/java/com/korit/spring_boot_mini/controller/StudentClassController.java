package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.AddStudentClassReqDto;
import com.korit.spring_boot_mini.dto.CancelClassReqDto;
import com.korit.spring_boot_mini.security.model.Principal;
import com.korit.spring_boot_mini.service.AccountService;
import com.korit.spring_boot_mini.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/class/std")
@RequiredArgsConstructor
public class StudentClassController {
    private final ClassService classService;

    @GetMapping("/list")
    public ResponseEntity<?> getStudentList(@AuthenticationPrincipal Principal principal) {
        Integer userId = principal.getUserId();
        return ResponseEntity.ok(classService.getStudentClass(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addClass(@RequestBody AddStudentClassReqDto addStudentClassReqDto,
                                      @AuthenticationPrincipal Principal principal) {
        Integer userId = principal.getUserId();
        return ResponseEntity.ok(classService.addStudentClass(addStudentClassReqDto, userId));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> cancelClass (@RequestBody CancelClassReqDto cancelClassReqDto,
                                          @AuthenticationPrincipal Principal principal) {
        Integer userId = principal.getUserId();
        return ResponseEntity.ok(classService.cancelClass(cancelClassReqDto, userId));
    }
}
