package com.vitzemtsov.learningmanagementsystem.repository;

import com.vitzemtsov.learningmanagementsystem.entity.Course;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<@NonNull Course,@NonNull Long> {
}