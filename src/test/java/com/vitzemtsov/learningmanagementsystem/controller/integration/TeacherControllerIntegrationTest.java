package com.vitzemtsov.learningmanagementsystem.controller.integration;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import com.vitzemtsov.learningmanagementsystem.repository.TeacherRepository;
import com.vitzemtsov.learningmanagementsystem.support.IntegrationTest;
import com.vitzemtsov.learningmanagementsystem.support.TestPage;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.TEACHERS;
import static org.assertj.core.api.Assertions.assertThat;

class TeacherControllerIntegrationTest extends IntegrationTest {

    @Autowired
    private TeacherRepository teacherRepository;

    private Long teacherId;

    @BeforeEach
    void setUp() {
        cleanDatabase();
        Teacher teacher = new Teacher();
        teacher.setFirstName("Иван");
        teacher.setLastName("Петров");
        teacherId = teacherRepository.save(teacher).getId();
    }

    @AfterEach
    void tearDown() {
        cleanDatabase();
    }

    private void cleanDatabase() {
        teacherRepository.deleteAllInBatch();
    }

    // ==================== ТЕСТЫ ====================

    @Test
    void createTeacher_shouldReturnCreated() {
        TeacherRequest request = teacherRequest("Анна", "Смирнова");

        ResponseEntity<@NonNull TeacherResponse> response = restClient.post()
                .uri(TEACHERS)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toEntity(TeacherResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getFirstName()).isEqualTo("Анна");
        assertThat(response.getBody().getLastName()).isEqualTo("Смирнова");
    }

    @Test
    void updateTeacher_shouldReturnUpdated() {
        TeacherRequest request = teacherRequest("Петр", "Сидоров");

        ResponseEntity<@NonNull TeacherResponse> response = restClient.put()
                .uri(TEACHERS + "/" + teacherId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toEntity(TeacherResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(teacherId);
        assertThat(response.getBody().getFirstName()).isEqualTo("Петр");
        assertThat(response.getBody().getLastName()).isEqualTo("Сидоров");
    }

    @Test
    void getById_shouldReturnTeacher() {
        ResponseEntity<@NonNull TeacherResponse> response = restClient.get()
                .uri(TEACHERS + "/" + teacherId)
                .retrieve()
                .toEntity(TeacherResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(teacherId);
        assertThat(response.getBody().getFirstName()).isEqualTo("Иван");
        assertThat(response.getBody().getLastName()).isEqualTo("Петров");
    }

    @Test
    void getAll_shouldReturnPageWithTeacher() {
        ResponseEntity<@NotNull TestPage<TeacherResponse>> response =
                restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path(TEACHERS)
                                .queryParam("page", 0)
                                .queryParam("size", 10)
                                .build())
                        .retrieve()
                        .toEntity(new ParameterizedTypeReference<>() {
                        });

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        TestPage<TeacherResponse> page = response.getBody();

        assertThat(page.getTotalElements()).isEqualTo(1);
        assertThat(page.getContent()).hasSize(1);

        TeacherResponse teacher = page.getContent().get(0);

        assertThat(teacher.getId()).isEqualTo(teacherId);
        assertThat(teacher.getFirstName()).isEqualTo("Иван");
        assertThat(teacher.getLastName()).isEqualTo("Петров");
    }

    private TeacherRequest teacherRequest(String firstName, String lastName) {
        TeacherRequest request = new TeacherRequest();
        request.setFirstName(firstName);
        request.setLastName(lastName);
        return request;
    }
}