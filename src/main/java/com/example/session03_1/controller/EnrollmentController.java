package com.example.session03_1.controller;

import com.example.session03_1.model.Enrollment;
import com.example.session03_1.service.EnrollmentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/enrollments")
    public List<Enrollment> findAllEnrollments() {
        return enrollmentService.findAllEnrollments();
    }
}