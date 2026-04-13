package ru.hogwarts.school;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.hogwarts.school.controller.StudentController;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;
import ru.hogwarts.school.repository.StudentRepository;
import ru.hogwarts.school.service.FacultyService;
import ru.hogwarts.school.service.StudentService;
import static reactor.core.publisher.Mono.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.Optional;


@WebMvcTest
class StudentControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository studentRepository;

    @SpyBean
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private static final String BASE_URL = "/students";

    @Test
    void testGetAllStudents() throws Exception {
        when(studentService.getAllStudents()).thenReturn(Collections.singletonList(new Student(/*...параметры...*/)));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testGetStudentById() throws Exception {
        Student student = new Student(/* ID=1, ... */);
        when(studentService.getStudentById(1L)).thenReturn(Optional.of(student));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testCreateStudent() throws Exception {
        String studentJson = "{\"name\": \"Новый Студент\", \"age\": 21}";
        Student createdStudent = new Student(/* ID=1, name="Новый Студент", age=21 */);

        when(studentService.createStudent(any(Student.class))).thenReturn(createdStudent);

        mockMvc.perform(MockMvcRequestBuilders.post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studentJson))
                .andExpect(status().isCreated()) // Ожидаем 201 Created
                .andExpect(jsonPath("$.name").value("Новый Студент"));
    }

    @Test
    void testUpdateStudent() throws Exception {
        String updatedStudentJson = "{\"name\": \"Обновленный Студент\", \"age\": 22}";
        Student updatedStudent = new Student(/* ID=1, name="Обновленный Студент", age=22 */);

        when(studentService.updateStudent(eq(1L), any(Student.class))).thenReturn(Optional.of(updatedStudent));

        mockMvc.perform(MockMvcRequestBuilders.put(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedStudentJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Обновленный Студент"));
    }

    @Test
    void testDeleteStudent() throws Exception {
        when(studentService.deleteStudent(1L)).thenReturn(true); // Предполагаем, что удаление успешно

        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent()); // Ожидаем 204 No Content после успешного удаления
    }

    @Test
    void testGetStudentByIdNotFound() throws Exception {
        when(studentService.getStudentById(999L)).thenReturn(Optional.empty()); // Несуществующий ID

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound()); // Ожидаем 404 Not Found
    }

}