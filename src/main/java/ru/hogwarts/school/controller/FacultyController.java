package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.service.FacultyService;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/faculties")
public class FacultyController {

    private final FacultyService facultyService;

    @Autowired
    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // Получить все факультеты
    @GetMapping
    public ResponseEntity<Collection<Faculty>> getAllFaculties() {
        return ResponseEntity.ok(facultyService.getAllFaculties());
    }

    // Создать факультет
    @PostMapping
    public ResponseEntity<Faculty> createFaculty(@RequestBody Faculty faculty) {
        Faculty createdFaculty = facultyService.createFaculty(faculty);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFaculty);
    }

    // Получить факультет по ID
    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFacultyById(@PathVariable Long id) {
        Optional<Faculty> faculty = facultyService.getFacultyById(id);
        return faculty.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Обновить факультет
    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(@PathVariable Long id, @RequestBody Faculty facultyDetails) {
        Optional<Faculty> optionalFaculty = facultyService.getFacultyById(id);
        if (optionalFaculty.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Faculty faculty = optionalFaculty.get();
        faculty.setName(facultyDetails.getName());
        faculty.setColor(facultyDetails.getColor());
        Faculty updatedFaculty = facultyService.updateFaculty(faculty);
        return ResponseEntity.ok(updatedFaculty);
    }

    // Удалить факультет
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
        if (facultyService.getFacultyById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        facultyService.deleteFaculty(id);
        return ResponseEntity.noContent().build();
    }

    // Поиск факультета по имени или цвету
    @GetMapping("/search")
    public ResponseEntity<List<Faculty>> findFaculties(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String color) {
        if (name == null && color == null) {
            return ResponseEntity.badRequest().build();
        }
        List<Faculty> faculties = facultyService.findFacultiesByNameOrColor(name, color);
        if (faculties.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculties);
    }

    // Получить студентов факультета
    @GetMapping("/{facultyId}/students")
    public ResponseEntity<List<Student>> getStudentsOfFaculty(@PathVariable Long facultyId) {
        if (facultyService.getFacultyById(facultyId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<Student> students = facultyService.getStudentsOfFaculty(facultyId);
        return ResponseEntity.ok(students);
    }
}