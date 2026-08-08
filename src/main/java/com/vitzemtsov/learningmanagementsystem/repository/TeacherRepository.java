package com.vitzemtsov.learningmanagementsystem.repository;

import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<@NonNull Teacher,@NonNull Long> {
}