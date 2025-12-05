package com.korit.spring_boot_mini.service;

import com.korit.spring_boot_mini.dto.*;
import com.korit.spring_boot_mini.entity.Cls;
import com.korit.spring_boot_mini.entity.StudentClass;
import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.repository.ClassRepository;
import com.korit.spring_boot_mini.repository.UserRepository;
import io.jsonwebtoken.security.Jwks;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClassService {
    private final ClassRepository classRepository;
    private final UserRepository userRepository;

    public ApiRespDto<?> getALlClass(String username) {
        int foundRoleId = userRepository.findRoleIdByUsername(username);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        return new ApiRespDto<>("success", "조회 성공", classRepository.getAllClass());
    }

    public ApiRespDto<?> addClass(AddClassReqDto addClassReqDto, String username) {
        int foundRoleId = userRepository.findRoleIdByUsername(username);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<Cls> foundClass = classRepository.findClassByClassName(addClassReqDto.getClassName());
        if (foundClass.isPresent()) {
            return new ApiRespDto<>("failed", "이미 존재하는 클래스입니다", null);
        }

        classRepository.addClass(addClassReqDto.toEntity());
        return new ApiRespDto<>("success" , "클래스 추가 완료", null);
    }

    public ApiRespDto<?> deleteClass (DeleteClassReqDto deleteClassReqDto, String adminUsername) {

        int foundRoleId = userRepository.findRoleIdByUsername(adminUsername);

        if (foundRoleId != 1) {
            return new ApiRespDto<>("failed", "관리자만 이용가능함", null);
        }

        Optional<Cls> foundClass = classRepository.findClassByClassName(deleteClassReqDto.getClassName());
        if (foundClass.isEmpty()) {
            return new ApiRespDto<>("failed", "삭제할 클래스가 없습니다", null);
        }

        int delClass = classRepository.deleteClass(deleteClassReqDto.getClassName());
        if (delClass != 1) {
            return new ApiRespDto<>("failed", "삭제 실패", null);
        }

        return new ApiRespDto<>("success", "삭제 성공", null);
    }

    public ApiRespDto<?> getStudentClass (Integer userId) {
        Optional<User> foundUser = userRepository.findUserByUserId(userId);
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "사용자 정보가 없습니다", null);
        }

        List<StudentClass> foundList = classRepository.getStudentClass(userId);
        if (foundList.isEmpty()) {
            return new ApiRespDto<>("failed", "수강중인 강의가 없습니다", null);
        }

        return new ApiRespDto<>("success", "조회 성공", foundList);
    }

    public ApiRespDto<?> addStudentClass (AddStudentClassReqDto addStudentClassReqDto, Integer userId) {
        Optional<Cls> foundClass = classRepository.findClassByClassName(addStudentClassReqDto.getClassName());
        if (foundClass.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 클래스가 존재하지 않습니다", null);
        }
        StudentClass studentClass = StudentClass.builder()
                .userId(userId)
                .classId(foundClass.get().getClassId())
                .build();
        classRepository.addStudentClass(studentClass);
        return new ApiRespDto<>("success", "수강신청 성공", null);
    }

    public ApiRespDto<?> cancelClass(CancelClassReqDto cancelClassReqDto, Integer userId) {
        Optional<User> foundUser = userRepository.findUserByUserId(userId);
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "유저 정보가 존재하지않습니다", null);
        }
        Optional<Cls> foundClass = classRepository.findClassByClassName(cancelClassReqDto.getClassName());
        if (foundClass.isEmpty()) {
            return new ApiRespDto<>("failed", "클래스 정보가 없습니다", null);
        }

        List<StudentClass> foundStudentClass = classRepository.getStudentClass(userId);
        if (foundStudentClass.isEmpty()) {
            return new ApiRespDto<>("failed", "신청한 클래스가 없습니다", null);
        }
        classRepository.cancelClass(userId, foundClass.get().getClassId());
        return new ApiRespDto<>("success", "수강취소 완료", null);
    }
}
