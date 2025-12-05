package com.korit.spring_boot_mini.repository;

import com.korit.spring_boot_mini.entity.User;
import com.korit.spring_boot_mini.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final UserMapper userMapper;

    public Optional<User> findUserByUserId(Integer userId) {
        return userMapper.findUserByUserId(userId);
    }

    public Optional<User> findUserByUsername(String username) {
        return userMapper.findUserByUsername(username);
    }

    public Optional<User> addUser (User user) {
        try {
            userMapper.addUser(user);
        } catch (DuplicateKeyException e) {
            return Optional.empty();
        }
        return Optional.of(user);
    }
    public int modifyPassword(User user) {
        return userMapper.modifyPassword(user);
    }

    public int findRoleIdByUsername(String username) {
        return userMapper.findRoleIdByUsername(username);
    }

    public int deleteUserByUsername (String username) {
        return userMapper.deleteUserByUsername(username);
    }
}
