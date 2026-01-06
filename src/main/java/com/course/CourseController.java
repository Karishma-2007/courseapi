package com.course;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;
 

@RestController
@RequestMapping("/course")
public class CourseController {

	static List<Course> courses=new ArrayList<>();
	
	static {
		courses.add(new Course(1L,"Java",3000));          // Static block → runs once when class loads
		courses.add(new Course(2L,"SpringBoot",5000));
	}
	
	
	
	
	@GetMapping("/getAllCourses")
	public List<Course> getAllCourses(){
		return courses;
	}
	@GetMapping("/getCourseById/{id}")
	public Course getCourseById(@PathVariable Long id) {
		for(Course c : courses) {
			if(c.getId().equals(id)){
				return c;
			}
		}
		return null;
	}
	
	
	
	@PostMapping("/addNewCourse")
	public String addNewCourse(@RequestBody Course course) {
		courses.add(course);
		return "Course Added Successfully";
	}
	
	
	
	@PutMapping("/updateCoursePrice/{id}/{price}")
	public String updateCoursePrice(@PathVariable Long id, @PathVariable double price) {
		for(Course c : courses) {
			if(c.getId().equals(id)) {
				c.setPrice(price);
				return "Price Updated";
			}
		}
		return "Course Not Found";
	}
	
	
	
	@DeleteMapping("/deleteCourse/{id}")
	public String deleteCourse(@PathVariable Long id) {
		courses.removeIf(c -> c.getId().equals(id));
		return "Course deleted succefully";
	}
	
}
