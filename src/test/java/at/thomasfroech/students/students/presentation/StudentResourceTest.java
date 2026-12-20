package at.thomasfroech.students.students.presentation;

import at.thomasfroech.students.common.*;
import at.thomasfroech.students.students.Student;
import at.thomasfroech.students.students.StudentPort;
import at.thomasfroech.students.students.StudentStatusEnum;
import at.thomasfroech.students.students.commands.CreateStudentCommand;
import at.thomasfroech.students.students.richtypes.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(StudentResource.class)
class StudentResourceTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentPort studentPort;

    private Student sampleStudent() {
        return new Student(
                new StudentId("123"),
                new StudentRef("S-2026-0001"),
                new StudentFirstName("Anna"),
                new StudentLastName("Muster"),
                new StudentEmail("anna@example.com"),
                new CompanyName("ACME"),
                new StudentPhone("+43123456"),
                sampleAddress(),
                null,
                LocalDate.of(2026, 1, 15),
                StudentStatusEnum.ACTIVE,
                true,
                List.of());
    }

    private PostalAddress sampleAddress() {
        return new PostalAddress(
                new StreetName("Hauptstrasse"),
                new HouseNumber("1"),
                new PostalCode("2020"),
                new CityName("Hollabrunn"),
                new CountryCode("AT"));
    }

    private CreateStudentCommand validCommand() {
        return new CreateStudentCommand(
                new StudentFirstName("Anna"),
                new StudentLastName("Muster"),
                new StudentEmail("anna@example.com"),
                new CompanyName("ACME"),
                new StudentPhone("+43123456"),
                sampleAddress(),
                null,
                LocalDate.of(2026, 1, 15),
                StudentStatusEnum.ACTIVE,
                List.of());
    }

    @Test
    void list_returns_ok_with_links() throws Exception {
        when(studentPort.findAll()).thenReturn(List.of(sampleStudent()));

        mockMvc.perform(MockMvcRequestBuilders.get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.studentResponseList[0].ref").value("S-2026-0001"))
                .andExpect(jsonPath("$._embedded.studentResponseList[0].firstName").value("Anna"));
    }

    @Test
    void list_empty_returns_ok() throws Exception {
        when(studentPort.findAll()).thenReturn(List.of());

        mockMvc.perform(MockMvcRequestBuilders.get("/students"))
                .andExpect(status().isOk());
    }

    @Test
    void get_student_found_returns_ok() throws Exception {
        when(studentPort.findByRef(any())).thenReturn(Optional.of(sampleStudent()));

        mockMvc.perform(MockMvcRequestBuilders.get("/students/S-2026-0001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ref").value("S-2026-0001"))
                .andExpect(jsonPath("$.firstName").value("Anna"))
                .andExpect(jsonPath("$.email").value("anna@example.com"));
    }

    @Test
    void get_student_not_found_returns_404() throws Exception {
        when(studentPort.findByRef(any())).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get("/students/UNKNOWN"))
                .andExpect(status().isNotFound());
    }

    @Test
    void post_student_returns_created_with_location() throws Exception {
        when(studentPort.create(any())).thenReturn(sampleStudent());

        mockMvc.perform(MockMvcRequestBuilders.post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validCommand())))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/students/S-2026-0001"))
                .andExpect(jsonPath("$.ref").value("S-2026-0001"))
                .andExpect(jsonPath("$._links.self.href").exists());
    }

    @Test
    void post_student_without_home_address_returns_400() throws Exception {
        var cmd = new CreateStudentCommand(
                new StudentFirstName("Anna"),
                new StudentLastName("Muster"),
                new StudentEmail("anna@example.com"),
                null,
                null,
                null,
                null,
                LocalDate.of(2026, 1, 15),
                StudentStatusEnum.ACTIVE,
                List.of());

        mockMvc.perform(MockMvcRequestBuilders.post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(studentPort);
    }

    @Test
    void post_student_without_first_name_returns_400() throws Exception {
        var cmd = new CreateStudentCommand(
                null,
                new StudentLastName("Muster"),
                new StudentEmail("anna@example.com"),
                null,
                null,
                sampleAddress(),
                null,
                LocalDate.of(2026, 1, 15),
                StudentStatusEnum.ACTIVE,
                List.of());

        mockMvc.perform(MockMvcRequestBuilders.post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(studentPort);
    }
}
