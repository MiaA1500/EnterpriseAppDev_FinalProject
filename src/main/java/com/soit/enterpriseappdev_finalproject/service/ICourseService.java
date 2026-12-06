package com.soit.enterpriseappdev_finalproject.service;

import com.soit.enterpriseappdev_finalproject.entity.Course;

import java.util.List;

public interface ICourseService {
    List<Course> findAll();
    List<Course> findByStudentId(int studentId);
    Course findById(int id);
    void save(Course course);
    void deleteById(int id);
}
