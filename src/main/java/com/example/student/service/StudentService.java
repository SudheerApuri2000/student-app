package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.example.student.exception.StudentNotFoundException;

@Service
public class StudentService {
   private final StudentRepository studentRepository;

   public StudentService(StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

   public Student createStudent(Student student) {
      return studentRepository.save(student);
   }

   public List<Student> getAllStudents() {
      return studentRepository.findAll();
   }
   public Student getStudentByIdStudent(Long id) {
      return studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException("Student not found with Id " + id));
   }
}
