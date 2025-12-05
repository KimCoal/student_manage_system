package com.korit.spring_boot_mini.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeleteClassReqDto {
    private String className;
}
