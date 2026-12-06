package com.soit.enterpriseappdev_finalproject.dao;

import com.soit.enterpriseappdev_finalproject.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByStudentIdOrderByYearDescTermAscCourseNameAsc(int studentId);

    List<Course> findAllByOrderByYearDescTermAscCourseNameAsc();
}
