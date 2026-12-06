package com.soit.enterpriseappdev_finalproject.service;

import com.soit.enterpriseappdev_finalproject.dao.CourseRepository;
import com.soit.enterpriseappdev_finalproject.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService implements ICourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository theCourseRepository) {
        courseRepository = theCourseRepository;
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAllByOrderByYearDescTermAscCourseNameAsc();
    }

    @Override
    public List<Course> findByStudentId(int studentId) {
        return courseRepository.findByStudentIdOrderByYearDescTermAscCourseNameAsc(studentId);
    }

    @Override
    public Course findById(int theId) {
        return courseRepository.findById(theId).orElse(null);
    }

    @Override
    public void save(Course theCourse) {
        courseRepository.save(theCourse);
    }

    @Override
    public void deleteById(int id) {
        courseRepository.deleteById(id);
    }
}
