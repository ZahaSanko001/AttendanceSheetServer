package com.attendancesys.attendance.services;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.attendancesys.attendance.exception.AuthenticationException;
import com.attendancesys.attendance.exception.InvalidInputException;
import com.attendancesys.attendance.exception.UserAlreadyExistsException;
import com.attendancesys.attendance.model.Teacher;
import com.attendancesys.attendance.repository.TeacherRepo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepo teacherRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    String jwtSecret = "WhoeverCollectsZahaSanko'sBonesWillHaveAnyKindOfWishGranted";
    private final SecretKey jwtSecretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    private final long jwtExpirationMs = 604800000; // 7 days

    public Teacher signup(Teacher teacher) {
        if (teacher.getEmail() == null || teacher.getEmail().trim().isEmpty()) {
            throw new InvalidInputException("Email is required");
        }
        
        if (teacher.getPassphrase() == null || teacher.getPassphrase().trim().isEmpty()) {
            throw new InvalidInputException("Passphrase is required");
        }
        
        if (teacher.getPassphrase().length() < 8) {
            throw new InvalidInputException("Passphrase must be at least 8 characters long");
        }

        if (teacherRepo.findByEmail(teacher.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("A user with this email already exists");
        }

        teacher.setPassphrase(encoder.encode(teacher.getPassphrase()));
        return teacherRepo.save(teacher);
    }

    public String login(String email, String rawPassphrase) {
        Teacher teacher = authenticate(email, rawPassphrase);
        return generateJwtToken(teacher);
    }

    private Teacher authenticate(String email, String rawPassphrase) {
        if (email == null || email.trim().isEmpty() || 
            rawPassphrase == null || rawPassphrase.trim().isEmpty()) {
            throw new InvalidInputException("Email and passphrase are required");
        }

        Teacher teacher = teacherRepo.findByEmail(email)
            .orElseThrow(() -> new AuthenticationException("User not found"));

        if (!encoder.matches(rawPassphrase, teacher.getPassphrase())) {
            throw new AuthenticationException("Invalid passphrase");
        }

        return teacher;
    }

    private String generateJwtToken(Teacher teacher) {
        String token = Jwts.builder()
            .setSubject(teacher.getEmail())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
            .signWith(jwtSecretKey, SignatureAlgorithm.HS256)
            .compact();
        return token;
    }



/*         public boolean authenticate(String email, String rawPassphrase) {
            return teacherRepo.findByEmail(email)
                .map(teacher -> encoder.matches(rawPassphrase, teacher.getPassphrase()))
                .orElse(false);
        } */

/*     public String login(String email, String rawPassphrase) {
        Optional<Teacher> teacherOpt = teacherRepo.findByEmail(email);
        if (teacherOpt.isPresent()) {
            Teacher teacher = teacherOpt.get();
            if (encoder.matches(rawPassphrase, teacher.getPassphrase())) {
                return Jwts.builder()
                        .setSubject(teacher.getEmail())
                        .setIssuedAt(new Date())
                        .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                        .signWith(SignatureAlgorithm.HS256, jwtSecret)
                        .compact();
            } else {
                throw new RuntimeException("Invalid passphrase");
            }
        } else {
            throw new RuntimeException("User not found");
        }
    } */

}
