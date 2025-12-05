package com.korit.spring_boot_mini.repository;

import com.korit.spring_boot_mini.entity.Cls;
import com.korit.spring_boot_mini.entity.StudentClass;
import com.korit.spring_boot_mini.mapper.ClassMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClassRepository {
    private final ClassMapper classMapper;

    public List<Cls> getAllClass() {
        return classMapper.getAllClass();
    }

    public List<StudentClass> getStudentClass (Integer userId) {
        return classMapper.findStudentClassByUserId(userId);
    }

    public Optional<Cls> findClassByClassName(String className) {
        return classMapper.findClassByClassName(className);
    }

    public void addClass (Cls cls) {
        classMapper.addClass(cls);
    }

    public void addStudentClass (StudentClass studentClass) {
        classMapper.addStudentClass(studentClass);
    }

    public int deleteClass (String className) {
        return classMapper.deleteClass(className);
    }

    public int cancelClass (Integer userId, Integer classId) {
        return classMapper.cancelClass(userId, classId);
    }
}
