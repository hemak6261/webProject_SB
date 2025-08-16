package com.springboot_rest.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot_rest.entity.Course;

public interface CourseRepo extends JpaRepository<Course,Serializable> {

}
