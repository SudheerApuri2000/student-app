package com.example.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.StudentResponse;

@RestController 
@RequestMapping("/api/students")
public class StudentController {
    @GetMapping
    public StudentResponse getStudent(){
        return new StudentResponse(121221L, "John Doe", "john.doe@example.com");
    }
}
