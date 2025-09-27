package com.attendancesys.attendance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.attendancesys.attendance.model.Course;
import com.attendancesys.attendance.repository.CourseRepo;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin
public class CourseController {

    @Autowired
    private CourseRepo courseRepo;

    @GetMapping
    public List<Course> getCoursesByTeacherId(@RequestParam Long teacher_id) {
        return courseRepo.findByTeacher_Id(teacher_id);
    }

}
