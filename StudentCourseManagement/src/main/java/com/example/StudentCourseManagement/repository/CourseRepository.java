package com.example.StudentCourseManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentCourseManagement.model.Course;

public interface CourseRepository extends JpaRepository<Course,Long> {

    
}
