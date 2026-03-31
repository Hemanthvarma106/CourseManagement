package com.klu.service;

import com.klu.model.Course;
import com.klu.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository repo;

    // Constructor Injection
    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    // Add Course
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // Get Course by ID
    public Optional<Course> getCourseById(Long id) {
        return repo.findById(id);
    }

    // Update Course
    public Course updateCourse(Long id, Course c) {
        Course course = repo.findById(id).orElseThrow();

        course.setTitle(c.getTitle());
        course.setDuration(c.getDuration());
        course.setFee(c.getFee());

        return repo.save(course);
    }

    // Delete Course
    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    // Search
    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}