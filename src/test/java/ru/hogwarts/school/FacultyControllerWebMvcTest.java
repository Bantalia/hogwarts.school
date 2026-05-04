package ru.hogwarts.school;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.hogwarts.school.controller.FacultyController;
import ru.hogwarts.school.controller.StudentController;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.repository.FacultyRepository;
import ru.hogwarts.school.repository.StudentRepository;
import ru.hogwarts.school.service.FacultyService;
import ru.hogwarts.school.service.StudentService;
import static reactor.core.publisher.Mono.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.Optional;


@WebMvcTest(FacultyController.class)
class FacultyControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FacultyRepository facultyRepository;

    @SpyBean
    private FacultyService facultyService;

    @InjectMocks
    private FacultyController facultyController;


    private static final String BASE_URL = "/faculties";

    @Test
    void testGetAllFaculties() throws Exception {
        when(facultyService.getAllFaculties()).thenReturn(Collections.singletonList(new Faculty(/*...*/)));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testGetFacultyById() throws Exception {
        Faculty faculty = new Faculty(/* ID=1, ... */);
        when(facultyService.getFacultyById(1L)).thenReturn(Optional.of(faculty));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testCreateFaculty() throws Exception {
        String facultyJson = "{\"name\": \"Факультет ИТ\", \"color\": \"Синий\"}";
        Faculty createdFaculty = new Faculty(/* ID=1, name="Факультет ИТ", color="Синий" */);

        when(facultyService.createFaculty(any(Faculty.class))).thenReturn(createdFaculty);

        mockMvc.perform(MockMvcRequestBuilders.post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(facultyJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Факультет ИТ"));
    }

    @Test
    void testUpdateFaculty() throws Exception {
        String updatedFacultyJson = "{\"name\": \"Обновленный Факультет ИТ\", \"color\": \"Красный\"}";
        Faculty updatedFaculty = new Faculty(/* ID=1, name="Обновленный Факультет ИТ", color="Красный" */);

        when(facultyService.updateFaculty(eq(1L), any(Faculty.class))).thenReturn(Optional.of(updatedFaculty));

        mockMvc.perform(MockMvcRequestBuilders.put(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedFacultyJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Обновленный Факультет ИТ"));
    }

    @Test
    void testDeleteFaculty() throws Exception {
        when(facultyService.deleteFaculty(1L)).thenReturn(true);

        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void testGetFacultyByIdNotFound() throws Exception {
        when(facultyService.getFacultyById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
