package com.korit.spring_boot_mini.service;

import com.korit.spring_boot_mini.dto.*;
import com.korit.spring_boot_mini.entity.StudentJournal;
import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.repository.JournalRepository;
import com.korit.spring_boot_mini.repository.UserRepository;
import com.korit.spring_boot_mini.security.model.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JournalService {
    private final JournalRepository journalRepository;
    private final UserRepository userRepository;

    public ApiRespDto<?> addJournal (AddJournalReqDto addJournalReqDto, String adminName) {
        int foundRoleId = userRepository.findRoleIdByUsername(adminName);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<User> foundUser = userRepository.findUserByUsername(addJournalReqDto.getUsername());

        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 유저는 존재하지않습니다", null);
        }

        StudentJournal studentJournal = StudentJournal.builder()
                .userId(foundUser.get().getUserId())
                .journalContent(addJournalReqDto.getJournalContent())
                .build();
        journalRepository.addJournal(studentJournal);
        return new ApiRespDto<>("success", "저널 추가 완료", null);

    }

    public ApiRespDto<?> getJournal(GetJournalReqDto getJournalReqDto, String adminName) {
        int foundRoleId = userRepository.findRoleIdByUsername(adminName);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<StudentJournal> foundJournal = journalRepository.findJournalByJournalId(getJournalReqDto.getStudentJournalId());
        if (foundJournal.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 저널이 존재하지않습니다", null);
        }

        return new ApiRespDto<>("success", "단건조회 성공", foundJournal);

    }

    public ApiRespDto<?> getJournalList(GetJournalListReqDto getJournalListReqDto, String adminName) {
        int foundRoleId = userRepository.findRoleIdByUsername(adminName);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }
        Optional<User> foundUser = userRepository.findUserByUserId(getJournalListReqDto.getUserId());
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 유저가 존재하지 않습니다", null);
        }

        List<StudentJournal> foundJournalList = journalRepository.findJournalListByUserId(foundUser.get().getUserId());
        if (foundJournalList.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 유저의 저널은 존재하지않습니다", null);
        }

        return new ApiRespDto<>("success", "전체 조회 성공", foundJournalList);

    }

    public ApiRespDto<?> modifyJournal (ModifyJournalReqDto modifyJournalReqDto, String adminName) {
        int foundRoleId = userRepository.findRoleIdByUsername(adminName);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<StudentJournal> foundJournal = journalRepository.findJournalByJournalId(modifyJournalReqDto.getStudentJournalId());
        if (foundJournal.isEmpty()) {
            return new ApiRespDto<>("failed", "저널이 존재하지 않습니다", null);
        }

        int modify = journalRepository.modifyJournal(modifyJournalReqDto.toEntity());
        return new ApiRespDto<>("success", "저널 수정 성공", null);

    }

    public ApiRespDto<?> deleteJournal(DeleteJournalReqDto deleteJournalReqDto, String adminName) {
        int foundRoleId = userRepository.findRoleIdByUsername(adminName);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능합니다", null);
        }

        Optional<StudentJournal> foundJournal = journalRepository.findJournalByJournalId(deleteJournalReqDto.getStudentJournalId());
        if (foundJournal.isEmpty()) {
            return new ApiRespDto<>("failed", "저널이 존재하지 않습니다", null);
        }

        int delete = journalRepository.deleteJournal(deleteJournalReqDto.getStudentJournalId());
        if (delete != 1) {
            return new ApiRespDto<>("failed", "삭제 실패", null);
        }

        return new ApiRespDto<>("success", "삭제 성공", null);

    }
}
