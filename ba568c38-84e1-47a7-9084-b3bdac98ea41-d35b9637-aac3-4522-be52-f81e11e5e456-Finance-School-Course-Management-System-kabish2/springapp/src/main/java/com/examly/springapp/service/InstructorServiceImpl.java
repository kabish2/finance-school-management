package com.examly.springapp.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    private final Map<Long, Instructor> instructorMap = new LinkedHashMap<>();
    private long currentId = 1L;

    @Autowired
    InstructorRepo repo;

    // CREATE
    @Override
    public Instructor addInstructor(Instructor instructor) {
        instructor.setInstructorId(currentId++);
        instructorMap.put(instructor.getInstructorId(), instructor);
        return instructor;
    }

    // READ ALL
    @Override
    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(instructorMap.values());
    }

    // READ BY ID
    @Override
    public Instructor getInstructorById(Long id) {
        return instructorMap.get(id);
    }

    // UPDATE
    @Override
    public Instructor updateInstructor(Long id, Instructor instructor) {
        instructor.setInstructorId(id);
        instructorMap.put(id, instructor);
        return instructor;
    }

    // DELETE
    @Override
    public void deleteInstructor(Long id) {
        instructorMap.remove(id);
    }

    // PAGINATION
    @Override
    public Page<Instructor> getInstructorsWithPagination(int pageNumber, int pageSize) {
        /*List<Instructor> instructors = new ArrayList<>(instructorMap.values());

        // Sort by instructorId ascending
        instructors.sort(Comparator.comparingLong(Instructor::getInstructorId));

        int start = Math.min(pageNumber * pageSize, instructors.size());
        int end = Math.min(start + pageSize, instructors.size());

        List<Instructor> content = (start <= end) ? instructors.subList(start, end) : Collections.emptyList();

        Pageable pageable = PageRequest.of(pageNumber, pageSize); 
        return new PageImpl<>(content, pageable, instructors.size()); */
        Pageable pageable = PageRequest.of(pageNumber,pageSize,Sort.by("instructorId").ascending());
        return repo.findAll(pageable);
    }

    // GET BY SPECIALIZATION
    @Override
    public List<Instructor> getInstructorBySpecialization(String specialization) {
        return instructorMap.values().stream()
                .filter(instr -> specialization.equalsIgnoreCase(instr.getSpecialization()))
                .collect(Collectors.toList());
    }
}
