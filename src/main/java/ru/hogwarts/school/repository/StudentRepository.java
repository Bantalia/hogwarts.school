package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // поиск по возрасту
    List<Student> findByAge(int age);

    // поиск по возрасту (диапозрн)
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // поиск по имени
    Optional<Student> findByName(String name);
}
