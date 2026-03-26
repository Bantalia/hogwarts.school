package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Faculty;

import java.util.List;
import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    // поиск по цвету
    List<Faculty> findByColor(String color);

    // поиск по имени
    Optional<Faculty> findByName(String name);

    // поиск по имени или цвету
    List<Faculty> findByNameIgnoreCaseOrColorIgnoreCase(String name, String color);
}