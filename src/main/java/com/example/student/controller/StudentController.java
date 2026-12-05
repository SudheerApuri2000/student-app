package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import com.example.student.dto.StudentResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponse createStudent(@RequestBody Student student) {
        Student savedStudent = studentService.createStudent(student);
        System.out.println(savedStudent);

        return new StudentResponse(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail());
    }

    @GetMapping
    public List<StudentResponse> getAllStudents() {

        List<Student> students = studentService.getAllStudents();
        System.out.println(students);

        return students.stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getName(),
                        student.getEmail()))
                .toList();
    }

    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable("id") Long id) {

        Student student = studentService.getStudentByIdStudent(id);

        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail());
    }
}
