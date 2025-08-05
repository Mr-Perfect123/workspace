package com.examly.springapp.service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepo repo;

    public Instructor addInstructor(Instructor instructor) {
        return repo.save(instructor);
    }

    public List<Instructor> getAllInstructors() {
        return repo.findAll();
    }
}
