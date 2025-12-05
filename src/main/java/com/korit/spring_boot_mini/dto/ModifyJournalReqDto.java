package com.korit.spring_boot_mini.dto;

import com.korit.spring_boot_mini.entity.StudentJournal;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModifyJournalReqDto {
    private Integer studentJournalId;
    private String newContent;

    public StudentJournal toEntity() {
        return StudentJournal.builder()
                .studentJournalId(studentJournalId)
                .journalContent(newContent)
                .build();
    }
}
