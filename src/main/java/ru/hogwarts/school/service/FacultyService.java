package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;
import ru.hogwarts.school.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;
    private final StudentRepository studentRepository; // связь ManyToOne

    @Autowired
    public FacultyService(FacultyRepository facultyRepository, StudentRepository studentRepository) {
        this.facultyRepository = facultyRepository;
        this.studentRepository = studentRepository;
    }

    //Находит факультеты по имени или цвету (регистронезависимо).
    public List<Faculty> searchFacultiesByNameOrColor(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("Запрос для поиска не может быть пустым.");
        }
        return facultyRepository.findByNameContainingIgnoreCaseOrColorContainingIgnoreCase(query.trim(), query.trim());
    }

    //Получает список студентов, по указанному факультету.
    public List<Student> getFacultyStudents(Long facultyId) {

        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new EntityNotFoundException("Факультет с ID " + facultyId + " не найден."));

        return studentRepository.findByFacultyId(facultyId);
    }

    // Получить все факультеты.
    public List<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

    // Получить факультеты по ID.
    public Faculty getFacultyById(Long id) {
        return facultyRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Факультет с ID " + id + " не найден."));
    }
}

