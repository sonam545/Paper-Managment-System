package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
