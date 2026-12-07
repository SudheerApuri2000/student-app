package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

import jakarta.validation.Valid;

import com.example.student.dto.StudentResponse;
import com.example.student.dto.ApiResponse;
import com.example.student.dto.PaginationResponse;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(@Valid @RequestBody Student student) {
        Student savedStudent = studentService.createStudent(student);
        System.out.println(savedStudent);

        StudentResponse response = new StudentResponse(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail());
        ApiResponse<StudentResponse> apiResponse = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Student created successfully",
                response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable("id") Long id) {

        Student student = studentService.getStudentByIdStudent(id);

        StudentResponse response = new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail());

        ApiResponse<StudentResponse> apiResponse = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Student fetched successfully",
                response);

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(@PathVariable("id") Long id,
            @RequestBody Student student) {
        Student updatedStudent = studentService.updateStudent(id, student);

        StudentResponse response = new StudentResponse(
                updatedStudent.getId(),
                updatedStudent.getName(),
                updatedStudent.getEmail());

        ApiResponse<StudentResponse> apiResponse = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Student updated successfully",
                response);

        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable("id") Long id) {
        studentService.deleteStudent(id);

        ApiResponse<Void> apiResponse = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Student deleted successfully", null);

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<StudentResponse>>> getAllStudents(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<Student> studentPage = studentService.getStudents(page, size);
        List<StudentResponse> students = studentPage.getContent()
                .stream()
                .map(student -> new StudentResponse(student.getId(), student.getName(), student.getEmail()))
                .toList();
                System.out.println(students);
        PaginationResponse<StudentResponse> pagination = new PaginationResponse<>(
                students,
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalElements(),
                studentPage.getTotalPages(),
                studentPage.isFirst(),
                studentPage.isLast());
        ApiResponse<PaginationResponse<StudentResponse>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Students fetched successfully",
                pagination);

        return ResponseEntity.ok(response);

    }

}
