package com.examly.springapp.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Course;

@Service
public class CourseServiceImpl implements CourseService {

    private final Map<Long, Course> courseMap = new LinkedHashMap<>();
    private long currentId = 1L;

    @Override
    public Course saveCourse(Course course) {
        course.setCourseId(currentId++);
        courseMap.put(course.getCourseId(), course);
        return course;
    }

    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    @Override
    public Course getCourseById(Long id) {
        return courseMap.get(id);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        course.setCourseId(id);
        courseMap.put(id, course);
        return course;
    }

    @Override
    public void deleteCourse(Long id) {
        courseMap.remove(id);
    }

    @Override
    public List<Course> getCoursesByInstructor(Long instructorId) {
        return courseMap.values().stream()
                .filter(c -> c.getInstructor() != null && c.getInstructor().getInstructorId().equals(instructorId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Course> getCoursesByLevel(String level) {
        return courseMap.values().stream()
                .filter(c -> c.getLevel() != null && c.getLevel().equalsIgnoreCase(level))
                .collect(Collectors.toList());
    }
}

