package com.korit.spring_boot_mini.repository;

import com.korit.spring_boot_mini.entity.UserRole;
import com.korit.spring_boot_mini.mapper.UserRoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRoleRepository {
    private final UserRoleMapper userRoleMapper;

    public void addUserRole (UserRole userRole) {
        userRoleMapper.addUserRole(userRole);
    }
}
