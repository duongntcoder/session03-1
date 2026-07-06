package com.example.session03_1.repository;

import com.example.session03_1.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1, "Nguyen Van C", 1));
        enrollments.add(new Enrollment(2, "Le Thi D", 2));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }
}