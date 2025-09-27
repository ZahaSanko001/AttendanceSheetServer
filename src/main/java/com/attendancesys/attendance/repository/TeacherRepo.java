package com.attendancesys.attendance.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.attendancesys.attendance.model.Teacher;

public interface TeacherRepo extends JpaRepository<Teacher, Long>{
    Optional<Teacher> findByEmail(String email);
}


