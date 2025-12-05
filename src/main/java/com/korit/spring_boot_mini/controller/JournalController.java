package com.korit.spring_boot_mini.controller;

import com.korit.spring_boot_mini.dto.*;
import com.korit.spring_boot_mini.security.model.Principal;
import com.korit.spring_boot_mini.service.JournalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journal")
@RequiredArgsConstructor
public class JournalController {
    private final JournalService journalService;

    @PostMapping("/add")
    public ResponseEntity<?> addJournal (@RequestBody AddJournalReqDto addJournalReqDto,
                                         @AuthenticationPrincipal Principal principal) {
        String adminName = principal.getUsername();
        return ResponseEntity.ok(journalService.addJournal(addJournalReqDto, adminName));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getJournal (@RequestBody GetJournalReqDto getJournalReqDto,
                                         @AuthenticationPrincipal Principal principal) {
        String adminName = principal.getUsername();
        return ResponseEntity.ok(journalService.getJournal(getJournalReqDto, adminName));
    }

    @GetMapping("/get/list")
    public ResponseEntity<?> getJournalList (@RequestBody GetJournalListReqDto getJournalListReqDto,
                                             @AuthenticationPrincipal Principal principal) {
        String adminName = principal.getUsername();
        return ResponseEntity.ok(journalService.getJournalList(getJournalListReqDto, adminName));
    }

    @PostMapping("/modify")
    public ResponseEntity<?> modifyJournal (@RequestBody ModifyJournalReqDto modifyJournalReqDto,
                                            @AuthenticationPrincipal Principal principal) {
        String adminName = principal.getUsername();
        return ResponseEntity.ok(journalService.modifyJournal(modifyJournalReqDto, adminName));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteJournal (@RequestBody DeleteJournalReqDto deleteJournalReqDto,
                                            @AuthenticationPrincipal Principal principal) {
        String adminName = principal.getUsername();
        return ResponseEntity.ok(journalService.deleteJournal(deleteJournalReqDto, adminName));
    }
}
