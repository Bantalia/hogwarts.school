package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;
import ru.hogwarts.school.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;


@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/count")
    public Long getStudentCount() {
        return studentRepository.countStudents();
    }

    // @GetMapping("/average-age")
    //  public Double getAverageAge() {
    //   Double avg = studentRepository.findAverageAge();
    //   return avg != null ? avg : 0.0; // возвращать 0.0 если студентов нет
    //}
    @GetMapping("/last-five")
    public List<Student> getLastFiveStudents() {
        Pageable pageable = PageRequest.of(0, 5);
        return studentRepository.findLastFiveStudents();
    }
    //Список имен на букву "А".
    @GetMapping("/students/names-a")
    public List<String> getNamesStartingWithA() {
        return studentRepository.findAll().stream()
                .map(Student::getName)
                .map(String::toUpperCase)
                .filter(name -> name.startsWith("A"))
                .sorted()
                .toList();
    }
    // Возвращает средний возраст всех студентов.
    @GetMapping("/students/average-age")
    public double getAverageAge() {
        return studentRepository.findAll().stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);
    }
    //  Возвращает самое длинное название факультета
    @GetMapping("/faculties/longest-name")
    public String getLongestFacultyName() {
        return studentRepository.findAll().stream()
                .map(Student::getFaculty)
                .map(Faculty::getName)
                .max(Comparator.comparingInt(String::length))
                .orElse("");

    }
//  Возвращать целочисленное значение
    @GetMapping("/calculate-sum")
    public int getOptimizedSum() {
        // Использование parallelStream() ускоряет расчет на многоядерных системах
        return Stream.iterate(1, a -> a + 1)
                .limit(1_000_000)
                .parallel() // Модификатор для параллельной обработки
                .reduce(0, Integer::sum);
    }

    // Вспомогательный метод для синхронизации
    private synchronized void printSynchronized(String name) {
        System.out.println(name);
    }
    // Параллельный вывод (без синхронизации)
    @GetMapping("/students/print-parallel")
    public void printParallel() {
        List<Student> students = studentRepository.findAll();
        if (students.size() < 6) return;

        // 1-2 в основном потоке
        System.out.println(students.get(0).getName());
        System.out.println(students.get(1).getName());

        // 3-4 в первом параллельном потоке
        Thread thread1 = new Thread(() -> {
            System.out.println(students.get(2).getName());
            System.out.println(students.get(3).getName());
        });

        // 5-6 во втором параллельном потоке
        Thread thread2 = new Thread(() -> {
            System.out.println(students.get(4).getName());
            System.out.println(students.get(5).getName());
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Синхронизированный вывод
    @GetMapping("/students/print-synchronized")
    public void printSynchronizedMode() {
        List<Student> students = studentRepository.findAll();
        if (students.size() < 6) return;

        // 1-2 в основном потоке
        printSynchronized(students.get(0).getName());
        printSynchronized(students.get(1).getName());

        // 3-4 в первом параллельном потоке
        Thread thread1 = new Thread(() -> {
            printSynchronized(students.get(2).getName());
            printSynchronized(students.get(3).getName());
        });

        // 5-6 во втором параллельном потоке
        Thread thread2 = new Thread(() -> {
            printSynchronized(students.get(4).getName());
            printSynchronized(students.get(5).getName());
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}