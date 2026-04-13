package ru.hogwarts.school;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private static final String BASE_URL = "/students";

    @Test
    public void testGetAllStudents() throws Exception {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL, String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testGetStudentById() throws Exception {
        // Предполагается, что студент с ID 1 существует
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testCreateStudent() throws Exception {
        String studentJson = "{\"name\": \"Новый Студент\", \"age\": 21}";
        ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL, studentJson, String.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    public void testUpdateStudent() throws Exception {
        String updatedStudentJson = "{\"name\": \"Обновленный Студент\", \"age\": 22}";
        restTemplate.put(BASE_URL + "/1", updatedStudentJson);
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteStudent() throws Exception {
        restTemplate.delete(BASE_URL + "/1");
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/1", String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetStudentByIdNotFound() throws Exception {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/999", String.class); // Несуществующий ID
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}