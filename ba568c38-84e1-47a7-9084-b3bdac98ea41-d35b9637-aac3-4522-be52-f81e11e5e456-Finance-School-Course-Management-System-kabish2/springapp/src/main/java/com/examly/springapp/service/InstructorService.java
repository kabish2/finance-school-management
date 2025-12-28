package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Instructor;

public interface InstructorService {

    // CREATE
    Instructor addInstructor(Instructor instructor);

    // READ ALL
    List<Instructor> getAllInstructors();

    // READ BY ID
    Instructor getInstructorById(Long id);

    // UPDATE
    Instructor updateInstructor(Long id, Instructor instructor);

    // DELETE
    void deleteInstructor(Long id);

    // PAGINATION
    Page<Instructor> getInstructorsWithPagination(int pageNumber, int pageSize);

    // GET BY SPECIALIZATION
    List<Instructor> getInstructorBySpecialization(String specialization);
}

