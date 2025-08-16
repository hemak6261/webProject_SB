package com.springboot_rest.service;

import java.util.List;

import com.springboot_rest.entity.Course;

public interface CourseService {
	public String upsert(Course course);
	public Course getById(Integer cid);
	public List<Course> getAllCourses();
	public String deleteById(Integer cid);
	

}
