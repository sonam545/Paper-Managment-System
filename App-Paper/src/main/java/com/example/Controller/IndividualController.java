package com.example.Controller;

import com.example.Entity.Student;
import com.example.Entity.Teacher;
import com.example.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/individuals")
public class IndividualController {

    @Autowired
    private TeacherRepository teacherRepo;

    @Autowired
    private StudentRepository studentRepo;

    // Save Teacher
    @PostMapping("/teacher")
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return teacherRepo.save(teacher);
    }

    // Save Student
    @PostMapping("/student")
    public Student createStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    // Get All Teachers
    @GetMapping("/teachers")
    public List<Teacher> getTeachers() {
        return teacherRepo.findAll();
    }

    // Get All Students
    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentRepo.findAll();
    }
}
