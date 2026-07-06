package com.example.session03_1.controller;

import com.example.session03_1.model.Course;
import com.example.session03_1.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<Course> findAllCourses() {
        return courseService.findAllCourses();
    }
}