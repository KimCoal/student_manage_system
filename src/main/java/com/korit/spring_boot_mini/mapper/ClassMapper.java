package com.korit.spring_boot_mini.mapper;

import com.korit.spring_boot_mini.entity.Cls;
import com.korit.spring_boot_mini.entity.StudentClass;
import io.jsonwebtoken.security.Jwks;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ClassMapper {
    List<Cls> getAllClass();
    Optional<Cls> findClassByClassName(String classNmae);
    void addClass(Cls cls);
    void addStudentClass(StudentClass studentClass);
    int deleteClass(String className);
    int cancelClass(Integer userId, Integer classId);
    List<StudentClass> findStudentClassByUserId(Integer userId);
}
