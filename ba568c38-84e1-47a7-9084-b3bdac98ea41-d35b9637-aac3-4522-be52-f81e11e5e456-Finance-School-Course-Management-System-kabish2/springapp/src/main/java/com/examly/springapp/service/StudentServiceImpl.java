package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Student;

@Service
public class StudentServiceImpl implements StudentService {

    private final Map<Long, Student> studentMap = new LinkedHashMap<>();
    private long currentId = 1L;

    @Override
    public Student addStudent(Student student) {
        student.setStudentId(currentId++);
        studentMap.put(student.getStudentId(), student);
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    @Override
    public Student getStudentById(Long id) {
        return studentMap.get(id);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        student.setStudentId(id);
        studentMap.put(id, student);
        return student;
    }

    @Override
    public Student getStudentByEmail(String email) {
        return studentMap.values().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
}

