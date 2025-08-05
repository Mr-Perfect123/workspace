package com.examly.springapp.controller;

import com.examly.springapp.exception.InvalidTeachingStyleException;
import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
public class InstructorController {

    @Autowired
    private InstructorService service;

    @PostMapping("/addInstructor")
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
        if (instructor.getTeachingStyle() == null || instructor.getTeachingStyle().trim().isEmpty()) {
            throw new InvalidTeachingStyleException("Teaching Style cannot be empty.");
        }
        Instructor savedInstructor = service.addInstructor(instructor);
        return new ResponseEntity<>(savedInstructor, HttpStatus.CREATED);
    }

    @GetMapping("/getAllInstructors")
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> list = service.getAllInstructors();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @ExceptionHandler(InvalidTeachingStyleException.class)
    public ResponseEntity<String> handleInvalidTeachingStyle(InvalidTeachingStyleException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
