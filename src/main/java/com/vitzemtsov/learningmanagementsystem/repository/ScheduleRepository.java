package com.vitzemtsov.learningmanagementsystem.repository;

import com.vitzemtsov.learningmanagementsystem.entity.Schedule;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ScheduleRepository extends JpaRepository<@NonNull Schedule, @NonNull Long>,
        JpaSpecificationExecutor<@NonNull Schedule> {

    void deleteByEndTimeBefore(LocalDateTime dateTime);

    boolean existsByCourse_Teacher_IdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long teacherId,
            LocalDateTime bufferedEndTime,
            LocalDateTime bufferedStartTime
    );

    boolean existsByCourseId(Long courseId);
}
