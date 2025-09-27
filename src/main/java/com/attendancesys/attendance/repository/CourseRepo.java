package com.attendancesys.attendance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.attendancesys.attendance.model.Course;

public interface CourseRepo extends JpaRepository<Course, Long>{
    Optional<Course> findByCode(String code);
    List<Course> findByTeacher_Id(Long teacher_id);
}
