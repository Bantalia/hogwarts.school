package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Получает список студентов, возраст которых находится в заданном диапазоне.
    @GetMapping("/age-range")
    public List<Student> getStudentsByAgeRange(
            @RequestParam(required = false) Integer min,
            @RequestParam(required = false) Integer max) {
        // Логика валидации и бизнес-правила вынесены в StudentService
        return studentService.getStudentsByAge(min, max);
    }

    // Получает факультет конкретного студента.
    @GetMapping("/{id}/faculty")
    public Faculty getStudentFaculty(@PathVariable Long studentId) {
        return studentService.getStudentFaculty(studentId);
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
