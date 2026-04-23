package ru.hogwarts.school;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;
import ru.hogwarts.school.repository.StudentRepository;
import ru.hogwarts.school.service.FacultyService;
import ru.hogwarts.school.service.StudentService;

import static reactor.core.publisher.Mono.when;


/* Из Урока
@WebMvcTest
public class WebHogwartsSchoolApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository studentRepository;

    @MockBean
    private FacultyRepository facultyRepository;

    @SpyBean
    private StudentService studentService;

    @SpyBean
    private FacultyService facultyService;


 @Test
    public void saveStudentTest () throws Exception {
     JSONObject studentObject= new JSONObject();
     studentObject.put("fgggg", "8");
     studentObject.put("hfjdhjfh", "16");

     Student student = new Student();
     student.setId("");
     student.setName("fgggg");
     student.setAge("8");

     when()

 }

}*/
