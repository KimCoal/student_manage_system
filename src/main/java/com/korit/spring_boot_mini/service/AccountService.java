package com.korit.spring_boot_mini.service;

import com.korit.spring_boot_mini.dto.ApiRespDto;
import com.korit.spring_boot_mini.dto.DeleteStdReqDto;
import com.korit.spring_boot_mini.dto.ModifyPasswordReqDto;
import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.repository.UserRepository;
import com.korit.spring_boot_mini.security.model.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public ApiRespDto<?> modifyPassword(ModifyPasswordReqDto modifyPasswordReqDto, Principal principal) {
        if (!modifyPasswordReqDto.getUsername().equals(principal.getUsername())) {
            return new ApiRespDto<>("failed", "잘못된 접근입니다", modifyPasswordReqDto.getUsername());
        }
        Optional<User> foundUser = userRepository.findUserByUsername(modifyPasswordReqDto.getUsername());
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "존재하지 않은 사용자", modifyPasswordReqDto.getUsername());
        }

        if (!bCryptPasswordEncoder.matches(modifyPasswordReqDto.getOldPassword(), foundUser.get().getPassword())) {
            return new ApiRespDto<>("failed", "기존 비밀번호가 일치하지 않습니다", null);
        }

        if (bCryptPasswordEncoder.matches(modifyPasswordReqDto.getNewPassword(), foundUser.get().getPassword())) {
            return new ApiRespDto<>("failed", "새 비밀번호는 기존 비밀번호와 달라야합니다", null);
        }

        int result = userRepository.modifyPassword(modifyPasswordReqDto.toEntity(bCryptPasswordEncoder));
        if (result != 1) {
            return new ApiRespDto<>("failed", "문제가 발생", null);
        }

        return new ApiRespDto<>("success", "비밀번호 변경 성공", null);
    }

    public ApiRespDto<?> deleteStd (DeleteStdReqDto deleteStdReqDto, String adminUsername) {

        int foundRoleId = userRepository.findRoleIdByUsername(adminUsername);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<User> foundDelUser = userRepository.findUserByUsername(deleteStdReqDto.getUsername());

        if (foundDelUser.isEmpty()) {
            return new ApiRespDto<>("failed", "삭제할 대상이 없습니다", null);
        }

        userRepository.deleteUserByUsername(deleteStdReqDto.getUsername());
        return new ApiRespDto<>("success", "학생계정 삭제 완료", null);

    }


}
