package com.springboot_rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot_rest.entity.Course;
import com.springboot_rest.repo.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {
	
	@Autowired
	private CourseRepo courseRepo;

	public String upsert(Course course) {
	courseRepo.save(course);
		return "sucess";
	}

	public Course getById(Integer cid) {
	Optional<Course> findById = 	courseRepo.findById(cid);
	if(findById.isPresent())
	{
		return findById.get();
	}
		return null ;
	}

	public List<Course> getAllCourses() {
		
		return courseRepo.findAll();
	}

	public String deleteById(Integer cid) {
		if(courseRepo.existsById(cid))
{
	courseRepo.deleteById(cid);
	return "recorde Delete success";
}else {
		return null;
	}
	
	}
}
