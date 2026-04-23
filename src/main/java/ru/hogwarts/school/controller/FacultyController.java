package ru.hogwarts.school.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/faculties")
public class FacultyController {

    private final FacultyService facultyService;

    @Autowired
    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // Поиск факультеты по имени или цвету (регистронезависимо).
    @GetMapping("/search")
    public List<Faculty> searchFaculties(
            @RequestParam(required = false) String query) {
        return facultyService.searchFacultiesByNameOrColor(query);
    }

    // Получает список студентов, по указанному факультету.
    @GetMapping("/{facultyId}/students")
    public List<Student> getFacultyStudents(@PathVariable Long facultyId) {
        return facultyService.getFacultyStudents(facultyId);
    }

    @GetMapping
    public List<Faculty> getAllFaculties() {
        return facultyService.getAllFaculties();
    }
}