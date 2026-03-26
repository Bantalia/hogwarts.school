package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // создание студента
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // получение студента по ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // обновление студента
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    // удаление студента по ID
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // получение всех студентов
    public Collection<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // получение студентов по возрасту
    public List<Student> getStudentsByAge(int age) {
        return studentRepository.findByAge(age);
    }

    // поиск студентов по возрасту в диапазоне
    public List<Student> getStudentsByAgeBetween(int minAge, int maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

    // поиск студента по имени (если нужно)
    public Optional<Student> getStudentByName(String name) {
        return studentRepository.findByName(name);
    }
}