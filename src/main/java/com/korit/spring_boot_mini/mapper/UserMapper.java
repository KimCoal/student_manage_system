package com.korit.spring_boot_mini.mapper;

import com.korit.spring_boot_mini.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findUserByUserId(Integer userId);
    Optional<User> findUserByUsername(String username);
    int findRoleIdByUsername (String username);
    int addUser (User user);
    int modifyPassword (User user);
    int deleteUserByUsername(String username);
}
