package com.korit.spring_boot_mini.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddJournalReqDto {
    private String username;
    private String journalContent;
}
