package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;


import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //Получает список студентов, возраст которых находится в заданном диапазоне.
    public List<Student> getStudentsByAge(Integer minAge, Integer maxAge) {
        if (minAge == null || maxAge == null) {
            throw new IllegalArgumentException("Минимальный и максимальный возраст должны быть указаны.");
        }
        if (minAge > maxAge) {
            throw new IllegalArgumentException("Минимальный возраст не может быть больше максимального.");
        }
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

    public Faculty getStudentFaculty(Long studentId) {
        // Получаем студента из репозитория, используя Optional
        Optional<Student> studentOptional = studentRepository.findById(studentId);

        // Проверяем, найден ли студент
        if (!studentOptional.isPresent()) {
            // Если студент не найден, выбрасываем исключение
            throw new EntityNotFoundException("Студент с ID " + studentId + " не найден.");
        }

        // Возвращаем факультет найденного студента
        return studentOptional.get().getFaculty();
    }

    // Получить всех студентов.
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    // Получить студента по ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Студент с ID " + id + " не найден."));
    }
}