package com.korit.spring_boot_mini.service;

import com.korit.spring_boot_mini.dto.ApiRespDto;
import com.korit.spring_boot_mini.dto.SigninReqDto;
import com.korit.spring_boot_mini.dto.SignupReqDto;
import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.entity.UserRole;
import com.korit.spring_boot_mini.repository.UserRepository;
import com.korit.spring_boot_mini.repository.UserRoleRepository;
import com.korit.spring_boot_mini.security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtUtils jwtUtils;

    public ApiRespDto<?> signup(SignupReqDto signupReqDto) {
        Optional<User> foundUser = userRepository.findUserByUsername(signupReqDto.getUsername());
        System.out.println(foundUser);
        if (foundUser.isPresent()) {
            return new ApiRespDto<>("failed", "이미 존재하는 username", null);
        }

        Optional<User> optionalUser = userRepository.addUser(signupReqDto.toEntity(bCryptPasswordEncoder));
        UserRole userRole = UserRole.builder()
                .userId(optionalUser.get().getUserId())
                .roleId(2)
                .build();
        userRoleRepository.addUserRole(userRole);
        return new ApiRespDto<>("success", "가입완료", null);
    }
    public ApiRespDto<?> adminSignup(SignupReqDto signupReqDto) {
        Optional<User> foundUser = userRepository.findUserByUsername(signupReqDto.getUsername());
        System.out.println(foundUser);
        if (foundUser.isPresent()) {
            return new ApiRespDto<>("failed", "이미 존재하는 username", null);
        }

        Optional<User> optionalUser = userRepository.addUser(signupReqDto.toEntity(bCryptPasswordEncoder));
        UserRole userRole = UserRole.builder()
                .userId(optionalUser.get().getUserId())
                .roleId(1)
                .build();
        userRoleRepository.addUserRole(userRole);
        return new ApiRespDto<>("success", "가입완료", null);
    }

    public ApiRespDto<?> signin(SigninReqDto signinReqDto) {

        Optional<User> foundUser = userRepository.findUserByUsername(signinReqDto.getUsername());
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "해당 유저 없음", null);
        }
        User user = foundUser.get();
        if (!bCryptPasswordEncoder.matches(signinReqDto.getPassword(), user.getPassword())) {
            return new ApiRespDto<>("failed", "정보 확인", null);
        }

        String token = jwtUtils.generateAccessToken(user.getUserId().toString());
        return new ApiRespDto<>("success", "로그인 성공", token);
    }

}
