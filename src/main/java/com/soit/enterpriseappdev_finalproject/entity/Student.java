package com.soit.enterpriseappdev_finalproject.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private int id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "major")
    private String Major;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Course> courses = new ArrayList<>();

    public Student() {}
    public Student(int id, String firstName, String lastName, String Major) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.Major = Major;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMajor() {
        return Major;
    }

    public void setMajor(String major) {
        Major = major;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses != null ? courses : new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (course != null) {
            courses.add(course);
            course.setStudent(this);
        }
    }

    public double getGpa() {
        if (courses == null || courses.isEmpty()) {
            return 0.0;
        }
        double totalQualityPoints = 0.0;
        int totalCredits = 0;
        for (Course course : courses) {
            if (course.getCreditHours() > 0) {
                totalQualityPoints += course.getGrade() * course.getCreditHours();
                totalCredits += course.getCreditHours();
            }
        }
        if (totalCredits == 0) {
            return 0.0;
        }
        return totalQualityPoints / totalCredits;
    }

    public int getTotalCreditHours() {
        if (courses == null || courses.isEmpty()) {
            return 0;
        }
        int totalCredits = 0;
        for (Course course : courses) {
            if (course.getCreditHours() > 0) {
                totalCredits += course.getCreditHours();
            }
        }
        return totalCredits;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", Major='" + Major + '\'' +
                '}';
    }
}
