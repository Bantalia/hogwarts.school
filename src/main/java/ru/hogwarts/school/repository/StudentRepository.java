package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Поиск студентов по возрасту в заданном диапазоне
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // Метод для поиска студентов по ID факультета
    List<Student> findByFacultyId(Long facultyId);

    // Метод для получения студентов по факультету (связь ManyToOne)
    List<Student> findByFaculty(Faculty faculty);

}
