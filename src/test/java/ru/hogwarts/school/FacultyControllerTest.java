package ru.hogwarts.school;

import org.junit.jupiter.api.Test;
import org.junit.Test;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FacultyControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private static final String BASE_URL = "/faculties";

    @Test
    public void testGetAllFaculties() throws Exception {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL, String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testGetFacultyById() throws Exception {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testCreateFaculty() throws Exception {
        String facultyJson = "{\"name\": \"Факультет ИТ\", \"color\": \"Синий\"}"; // Пример JSON
        ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL, facultyJson, String.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    public void testUpdateFaculty() throws Exception {
        String updatedFacultyJson = "{\"name\": \"Обновленный Факультет ИТ\", \"color\": \"Красный\"}";
        restTemplate.put(BASE_URL + "/1", updatedFacultyJson);
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteFaculty() throws Exception {
        restTemplate.delete(BASE_URL + "/1");
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode()); // Ожидаем 404 после удаления
    }

    @Test
    public void testGetFacultyByIdNotFound() throws Exception {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/999", String.class); // Несуществующий ID
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}