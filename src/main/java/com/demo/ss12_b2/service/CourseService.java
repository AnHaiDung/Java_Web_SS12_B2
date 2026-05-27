package com.demo.ss12_b2.service;

import com.demo.ss12_b2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }

        logger.warn("Course with id {} not found", id);
        throw new RuntimeException("Course not found with id: " + id);
    }

    public Course createCourse(Course course) {
        course.setId(nextId);
        nextId++;
        courses.add(course);

        logger.info("Created course successfully: {}", course.getCourseName());
        return course;
    }

    public Course updateCourse(Long id, Course newCourse) {
        Course oldCourse = getCourseById(id);

        oldCourse.setCourseName(newCourse.getCourseName());
        oldCourse.setInstructor(newCourse.getInstructor());
        oldCourse.setDurationHours(newCourse.getDurationHours());
        oldCourse.setFee(newCourse.getFee());

        logger.info("Updated course successfully with id: {}", id);
        return oldCourse;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}
