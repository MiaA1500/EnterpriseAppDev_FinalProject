package com.soit.enterpriseappdev_finalproject;

import com.soit.enterpriseappdev_finalproject.entity.Course;
import com.soit.enterpriseappdev_finalproject.entity.Student;
import com.soit.enterpriseappdev_finalproject.entity.Term;
import com.soit.enterpriseappdev_finalproject.service.ICourseService;
import com.soit.enterpriseappdev_finalproject.service.IStudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {

    private final ICourseService courseService;
    private final IStudentService studentService;

    public CourseController(ICourseService theCourseService, IStudentService theStudentService) {
        courseService = theCourseService;
        studentService = theStudentService;
    }

    //endpoints

    //PAGE - View Course List (for a specific student or all students)
    @GetMapping("/view")
    public String view(@RequestParam(value = "studentId", required = false) Integer studentId, Model theModel) {
        //Use studentId Query param to view specific student's courses
        if (studentId != null) {
            Student student = studentService.findById(studentId);
            if (student == null) {
                return "redirect:/student/view";
            }
            List<Course> courses = courseService.findByStudentId(studentId);
            theModel.addAttribute("student", student);
            theModel.addAttribute("courses", courses);
        } else {
            //List all courses
            List<Course> courses = courseService.findAll();
            theModel.addAttribute("courses", courses);
        }
        return "list-courses";
    }

    //PAGE - Add Course Page
    @GetMapping("/add")
    public String add(@RequestParam(value = "studentId", required = false) Integer studentId, Model theModel) {
        //Create empty course and default the year to the current year
        Course theCourse = new Course();
        theCourse.setYear(Year.now().getValue());

        //Pre-select the student if coming from a student's course page
        if (studentId != null) {
            Student student = studentService.findById(studentId);
            theCourse.setStudent(student);
        }

        //Populate dropdowns and form model attributes
        theModel.addAttribute("course", theCourse);
        theModel.addAttribute("students", studentService.findAll());
        theModel.addAttribute("terms", Term.values());
        theModel.addAttribute("returnStudentId", studentId);
        return "course-form";
    }

    //PAGE - Edit Course Page
    @GetMapping("/edit")
    public String edit(@RequestParam("courseId") int courseId,
                       @RequestParam(value = "studentId", required = false) Integer studentId,
                       Model theModel) {
        //Look up the course to edit; redirect back if not found
        Course theCourse = courseService.findById(courseId);
        if (theCourse == null) {
            return studentId != null ? "redirect:/course/view?studentId=" + studentId : "redirect:/course/view";
        }

        //Determine which student's course page the Back link should return to
        Integer backStudentId = studentId != null
                ? studentId
                : (theCourse.getStudent() != null ? theCourse.getStudent().getId() : null);

        //Populate dropdowns and form model attributes
        theModel.addAttribute("course", theCourse);
        theModel.addAttribute("students", studentService.findAll());
        theModel.addAttribute("terms", Term.values());
        theModel.addAttribute("returnStudentId", backStudentId);
        return "course-form";
    }

    //Create/Update course record and link it to the selected student
    @PostMapping("/save")
    public String save(@ModelAttribute("course") Course theCourse,
                       @RequestParam("studentId") int studentId) {
        Student student = studentService.findById(studentId);
        if (student != null) {
            theCourse.setStudent(student);
            courseService.save(theCourse);
        }
        return "redirect:/course/view?studentId=" + studentId;
    }

    //Delete course record
    @GetMapping("/delete")
    public String delete(@RequestParam("courseId") int courseId,
                         @RequestParam(value = "studentId", required = false) Integer studentId) {
        //Find the studentId before deleting so we can redirect back to that student's course list
        Integer redirectStudentId = studentId;
        if (redirectStudentId == null) {
            Course existing = courseService.findById(courseId);
            if (existing != null && existing.getStudent() != null) {
                redirectStudentId = existing.getStudent().getId();
            }
        }
        courseService.deleteById(courseId);
        return redirectStudentId != null
                ? "redirect:/course/view?studentId=" + redirectStudentId
                : "redirect:/course/view";
    }
}
