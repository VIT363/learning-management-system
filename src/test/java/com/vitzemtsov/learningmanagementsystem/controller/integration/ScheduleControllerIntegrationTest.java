package com.vitzemtsov.learningmanagementsystem.controller.integration;

import com.vitzemtsov.learningmanagementsystem.dto.request.ScheduleRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Course;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import com.vitzemtsov.learningmanagementsystem.repository.CourseRepository;
import com.vitzemtsov.learningmanagementsystem.repository.GroupRepository;
import com.vitzemtsov.learningmanagementsystem.repository.ScheduleRepository;
import com.vitzemtsov.learningmanagementsystem.repository.TeacherRepository;
import com.vitzemtsov.learningmanagementsystem.support.IntegrationTest;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.SCHEDULES;
import static org.assertj.core.api.Assertions.assertThat;

class ScheduleControllerIntegrationTest extends IntegrationTest {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private GroupRepository groupRepository;

    private Long courseId;
    private Long groupId;

    @BeforeEach
    void setup() {
        cleanDatabase();

        Teacher teacher = new Teacher();
        teacher.setFirstName("Иван");
        teacher.setLastName("Тимофеев");
        teacher = teacherRepository.save(teacher);

        Course course = new Course();
        course.setName("Java");
        course.setDescription("Middle");
        course.setTeacher(teacher);
        course = courseRepository.save(course);
        this.courseId = course.getId();

        Group group = new Group();
        group.setName("33");
        group = groupRepository.save(group);
        this.groupId = group.getId();
    }

    @AfterEach
    void tearDown() {
        cleanDatabase();
    }

    private void cleanDatabase() {
        scheduleRepository.deleteAllInBatch();
        courseRepository.deleteAllInBatch();
        groupRepository.deleteAllInBatch();
        teacherRepository.deleteAllInBatch();
    }

    @Test
    void createSchedule_shouldReturnCreated() {
        ScheduleRequest request = new ScheduleRequest();
        request.setCourseId(courseId);
        request.setGroupId(groupId);
        request.setStartTime(LocalDateTime.of(2026, 8, 10, 10, 0));
        request.setEndTime(LocalDateTime.of(2026, 8, 10, 11, 0));

        ResponseEntity<@NonNull ScheduleResponse> response = restClient.post()
                .uri(SCHEDULES)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toEntity(ScheduleResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();

        ScheduleResponse scheduleResponse = response.getBody();

        assertThat(scheduleResponse.getId()).isNotNull();
        assertThat(scheduleResponse.getCourseName()).isEqualTo("Java");
        assertThat(scheduleResponse.getGroupName()).isEqualTo("33");

        assertThat(scheduleResponse.getTeacher()).isNotNull();
        assertThat(scheduleResponse.getTeacher().getFirstName()).isEqualTo("Иван");
        assertThat(scheduleResponse.getTeacher().getLastName()).isEqualTo("Тимофеев");

        assertThat(scheduleResponse.getStartTime())
                .isEqualTo(LocalDateTime.of(2026, 8, 10, 10, 0));
        assertThat(scheduleResponse.getEndTime())
                .isEqualTo(LocalDateTime.of(2026, 8, 10, 11, 0));
    }
}