package com.attendancesys.attendance.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.attendancesys.attendance.model.Teacher;
import com.attendancesys.attendance.services.TeacherService;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody Teacher teacher) {
        Teacher savedTeacher = teacherService.signup(teacher);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Teacher registered successfully");
        response.put("teacher", Map.of(
            "id", savedTeacher.getId(),
            "name", savedTeacher.getName(),
            "email", savedTeacher.getEmail()
        ));

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

   @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        String token = teacherService.login(loginRequest.getEmail(), loginRequest.getPassphrase());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("tokenType", "Bearer");

        return ResponseEntity.ok(response);
    }

    public static class LoginRequest {
        private String email;
        private String passphrase;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassphrase() { return passphrase; }
        public void setPassphrase(String passphrase) { this.passphrase = passphrase; }
    }
}
