// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.data.domain.Page;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Instructor;
// import com.examly.springapp.service.InstructorService;

// @RestController
// @RequestMapping("/api/instructors")
// public class InstructorController {

//     private final InstructorService instructorService;

//     public InstructorController(InstructorService instructorService) {
//         this.instructorService = instructorService;
//     }

//     // CREATE
//     @PostMapping
//     public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
//         if(instructor.)
//         Instructor saved = instructorService.addInstructor(instructor);
//         try {
//             return new ResponseEntity<>(saved, HttpStatus.CREATED);
//         }catch(Exception obj) {
//             return ResponseEntity.status(400).build();
//         }
//     }

//     // READ ALL
//     @GetMapping
//     public ResponseEntity<List<Instructor>> getAllInstructors() {
//         List<Instructor> instructors = instructorService.getAllInstructors();
//         if (instructors.isEmpty()) {
//             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//         }
//         return new ResponseEntity<>(instructors, HttpStatus.OK);
//     }

//     // READ BY ID
//     @GetMapping("/{id}")
//     public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
//         Instructor instructor = instructorService.getInstructorById(id);
//         if (instructor == null) {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//         return new ResponseEntity<>(instructor, HttpStatus.OK);
//     }

//     // UPDATE
//     @PutMapping("/{id}")
//     public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
//         Instructor existing = instructorService.getInstructorById(id);
//         if (existing == null) {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//         Instructor updated = instructorService.updateInstructor(id, instructor);
//         return new ResponseEntity<>(updated, HttpStatus.OK);
//     }

   

//     // DELETE
//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
//         Instructor existing = instructorService.getInstructorById(id);
//         if (existing == null) {
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//         instructorService.deleteInstructor(id);
//         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//     }

//     @GetMapping("/page/{pageNumber}/{pageSize}")
//     public ResponseEntity<Page<Instructor>> getInstructorsWithPagination(
//             @PathVariable int pageNumber,
//             @PathVariable int pageSize) {

//         Page<Instructor> page_res = instructorService.getInstructorsWithPagination(pageNumber, pageSize);

//         return ResponseEntity.ok(page_res);
//     }

//     @GetMapping("/specialization/{specialization}")
//     public ResponseEntity<?> getInstructorBySpecialization(@PathVariable String specialization) {
//         List<Instructor> instructors = instructorService.getInstructorBySpecialization(specialization);

//         if (instructors.isEmpty()) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                     .body("No instructors found with specialization: " + specialization);
//         } 

//         return ResponseEntity.ok(instructors);
//     }
// }
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<Instructor> addInstructor(
            @RequestBody(required = false) Instructor instructor) {

        if (instructor == null) {
            return ResponseEntity.badRequest().build(); // 400
        }

        Instructor saved = instructorService.addInstructor(instructor);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); // 201
    }

    // ================= READ ALL =================
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> instructors = instructorService.getAllInstructors();
        if (instructors.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(instructors, HttpStatus.OK);
    }

    // ================= READ BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(instructor, HttpStatus.OK);
    }

    
    // ================= UPDATE =================
    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor) {

        Instructor existing = instructorService.getInstructorById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Instructor updated = instructorService.updateInstructor(id, instructor);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        Instructor existing = instructorService.getInstructorById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        instructorService.deleteInstructor(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ================= PAGINATION (DAY 9) =================
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Instructor>> getInstructorsWithPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {

        Page<Instructor> page = instructorService
                .getInstructorsWithPagination(pageNumber, pageSize);

        return ResponseEntity.ok(page);
    }

    // ================= DAY 12 =================
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getInstructorBySpecialization(
            @PathVariable String specialization) {

        List<Instructor> instructors =
                instructorService.getInstructorBySpecialization(specialization);

        if (instructors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No instructors found with specialization: " + specialization);
        }

        return ResponseEntity.ok(instructors);
    }
}


