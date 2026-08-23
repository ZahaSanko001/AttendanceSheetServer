package com.attendancesys.attendance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendancesys.attendance.model.Student;

public interface StudentRepo extends JpaRepository<Student, Long>{
    Optional<Student> findByStudentIdAndCourse_CodeAndUuid(String studentId, String code, String uuid);
    List<Student> findByCourse_Code(String code);
    List<Student> findByCourse_CodeAndUuidIn(String code, List<String> uuids);
}
