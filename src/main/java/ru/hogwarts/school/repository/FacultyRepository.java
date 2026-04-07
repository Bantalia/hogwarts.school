package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Faculty;


import java.util.List;
import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    // Поиск по цвету
    List<Faculty> findByColor(String color);

    // Поиск по имени
    Optional<Faculty> findByName(String name);

    // Поиск по имени или цвету
    List<Faculty> findByNameIgnoreCaseOrColorIgnoreCase(String name, String color);
}