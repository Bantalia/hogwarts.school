package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Student;


import java.util.List;


public interface StudentRepository extends JpaRepository<Student, Long> {

    // Поиск студентов по возрасту в заданном диапазоне
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // Поиск студентов по имени
    List<Student> findByNameContainingIgnoreCase(String name);

    // Поиск студентов по ID факультета
    List<Student> findByFacultyId(Long facultyId);


}
