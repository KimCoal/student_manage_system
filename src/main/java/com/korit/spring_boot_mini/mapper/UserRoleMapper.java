package com.korit.spring_boot_mini.mapper;

import com.korit.spring_boot_mini.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserRoleMapper {
    int addUserRole(UserRole userRole);
}
