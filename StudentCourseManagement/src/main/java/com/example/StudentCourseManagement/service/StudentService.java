package com.example.StudentCourseManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.StudentCourseManagement.model.Student;
import com.example.StudentCourseManagement.repository.StudentRepository;
@Service
public class StudentService {
        @Autowired
    private StudentRepository studentRepository;
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id,Student student){
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with "+id + "not present"));
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDepartment(student.getDepartment());
        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id){
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with "+id + "not present"));
        studentRepository.deleteById(id);
    }

}
