package com.korit.spring_boot_mini.dto;

import com.korit.spring_boot_mini.entity.Cls;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddClassReqDto {
    private String className;
    private String classDescription;

    public Cls toEntity() {
        return Cls.builder()
                .className(className)
                .classDescription(classDescription)
                .build();
    }
}
