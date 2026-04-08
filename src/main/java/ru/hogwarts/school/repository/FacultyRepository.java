package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Faculty;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
// Поиск по имени или цвету (регистронезависимо).
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    List<Faculty> findByNameContainingIgnoreCaseOrColorContainingIgnoreCase(String name, String color);

    // Поиск по точному совпадению по имени или цвета.
    List<Faculty> findByNameIgnoreCaseOrColorIgnoreCase(String name, String color);
}