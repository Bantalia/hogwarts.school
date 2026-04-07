package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;
import ru.hogwarts.school.repository.StudentRepository;


import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository; // Нужен для связи ManyToOne

    @Autowired
    public StudentService(StudentRepository studentRepository, FacultyRepository facultyRepository) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
    }

    // Получение всех студентов
    public Collection<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Создание студента
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // Получение студента по ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Обновление студента
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    // Удаление студента
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Получение студентов по возрасту в диапазоне
    public List<Student> getStudentsByAgeBetween(int minAge, int maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

    // Поиск студентов по имени
    public List<Student> findStudentsByNameIgnoreCase(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // Получение факультета студента
    public Optional<Faculty> getStudentFaculty(Long studentId) {
        return studentRepository.findById(studentId).map(Student::getFaculty);
    }

    // Метод для добавления студента к факультету (устанавливает связь)
    public Student addStudentToFaculty(Long studentId, Long facultyId) {
        Optional<Student> studentOptional = studentRepository.findById(studentId);
        Optional<Faculty> facultyOptional = facultyRepository.findById(facultyId);

        if (studentOptional.isPresent() && facultyOptional.isPresent()) {
            Student student = studentOptional.get();
            Faculty faculty = facultyOptional.get();

            // Убедимся, что старый факультет студента обновлен, если он был
            if (student.getFaculty() != null && !student.getFaculty().equals(faculty)) {
                student.getFaculty().removeStudent(student); // Удаляем из старого факультета
            }

            student.setFaculty(faculty); // Устанавливаем новый факультет
            faculty.addStudent(student); // Добавляем студента в список нового факультета (для двусторонней связи)

            studentRepository.save(student); // Сохраняем студента
            facultyRepository.save(faculty); // Сохраняем факультет - для обновления списка студентов
            return student;
        }
        // null - если студент или факультет не найдены
        return null;
    }
}