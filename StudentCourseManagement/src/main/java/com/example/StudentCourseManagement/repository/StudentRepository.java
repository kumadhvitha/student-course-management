package com.example.StudentCourseManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentCourseManagement.model.Student;

public interface  StudentRepository extends JpaRepository<Student, Long> {

}
