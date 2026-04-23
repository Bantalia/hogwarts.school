package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;
import ru.hogwarts.school.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/count")
    public Long getStudentCount() {
        return studentRepository.countStudents();
    }

    @GetMapping("/average-age")
    public Double getAverageAge() {
        Double avg = studentRepository.findAverageAge();
        return avg != null ? avg : 0.0; // возвращать 0.0 если студентов нет
    }

    @GetMapping("/last-five")
    public List<Student> getLastFiveStudents() {
        Pageable pageable = PageRequest.of(0, 5);
        return studentRepository.findLastFiveStudents();
    }
}