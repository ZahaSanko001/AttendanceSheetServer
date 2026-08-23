package com.attendancesys.attendance.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.attendancesys.attendance.model.Student;
import com.attendancesys.attendance.repository.StudentRepo;

@RestController
@RequestMapping("/api/students")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    @GetMapping
    public List<Student> getStudentsByCourse_code(@RequestParam String code) {
        return studentRepo.findByCourse_Code(code);
    }

    @GetMapping("/find")
    public  Optional<Student> getStudentByStudentIdAndCourse_CodeAndUuid(
        @RequestParam String studentId,
        @RequestParam String code,
        @RequestParam String uuid) {

            return studentRepo.findByStudentIdAndCourse_CodeAndUuid(studentId, code, uuid);
        }
    
    @GetMapping("/verify")
    public List<Student> verifyStudents(@RequestParam String code, @RequestParam List<String> uuids) {
        return studentRepo.findByCourse_CodeAndUuidIn(code, uuids);
    }
    
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

}
