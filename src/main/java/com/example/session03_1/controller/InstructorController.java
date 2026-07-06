package com.example.session03_1.controller;

import com.example.session03_1.model.Instructor;
import com.example.session03_1.service.InstructorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping("/instructors")
    public List<Instructor> findAllInstructors() {
        return instructorService.findAllInstructors();
    }
}