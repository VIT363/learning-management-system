package com.vitzemtsov.learningmanagementsystem.repository;

import com.vitzemtsov.learningmanagementsystem.entity.Group;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<@NonNull Group,@NonNull Long> {
}
