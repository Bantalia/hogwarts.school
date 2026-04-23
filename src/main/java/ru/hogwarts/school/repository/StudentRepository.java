package ru.hogwarts.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;


import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Поиск студентов по возрасту в заданном диапазоне
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // Метод для поиска студентов по ID факультета
    List<Student> findByFacultyId(Long facultyId);

    // Метод для получения студентов по факультету (связь ManyToOne)
    List<Student> findByFaculty(Faculty faculty);

    @Query("SELECT COUNT(s) FROM Student s")
    Long countStudents();

    @Query("SELECT AVG(s.age) FROM Student s")
    Double findAverageAge();

    @Query("SELECT s FROM Student s ORDER BY s.id DESC")
    List<Student> findLastFiveStudents(Pageable pageable);


    // Метод для получения количества всех студентов
    @Query("SELECT COUNT(s) FROM Student s")
    Long countAllStudents();

    // Метод для получения среднего возраста студентов
    @Query("SELECT COALESCE(AVG(s.age), 0) FROM Student s")
    Double averageStudentAge();

    // Метод для получения последних 5 студентов по id
    @Query(value = "SELECT * FROM Students ORDER BY id DESC LIMIT 5", nativeQuery = true)
    List<Student> findLastFiveStudents();

}
