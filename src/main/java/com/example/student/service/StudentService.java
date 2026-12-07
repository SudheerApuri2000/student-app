package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.example.student.exception.StudentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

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
   public Student updateStudent(Long id, Student updatedStudent){
      Student existingStudent = getStudentByIdStudent(id);
      existingStudent.setName(updatedStudent.getName());
      existingStudent.setEmail(updatedStudent.getEmail());
          existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setCourse(updatedStudent.getCourse());
        existingStudent.setYear(updatedStudent.getYear());

        return studentRepository.save(existingStudent);
   }

   public void deleteStudent(Long id){
      Student existingStudent = getStudentByIdStudent(id);
      studentRepository.delete(existingStudent);
   }

   public Page<Student> getStudents(int page, int size){
      Pageable pageable = PageRequest.of(page, size);

      return studentRepository.findAll(pageable);
   }
}
