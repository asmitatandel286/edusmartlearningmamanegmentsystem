package com.example.edusmartlearningsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.edusmartlearningsystem.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
