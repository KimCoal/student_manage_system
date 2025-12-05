package com.korit.spring_boot_mini.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cls {
    private Integer classId;
    private String className;
    private String classDescription;
    private LocalDateTime createDt;
    private LocalDateTime updateDt;
}
