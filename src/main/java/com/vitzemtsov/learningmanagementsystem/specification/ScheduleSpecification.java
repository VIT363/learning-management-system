package com.vitzemtsov.learningmanagementsystem.specification;

import com.vitzemtsov.learningmanagementsystem.entity.Schedule;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.domain.Specification;

public final class ScheduleSpecification {

    private ScheduleSpecification() {
    }

    public static Specification<@NonNull Schedule> byFilter(Long groupId,
                                                            Long teacherId) {

        Specification<@NonNull Schedule> specification = Specification.allOf();

        if (groupId != null) {
            specification = specification.and(hasGroup(groupId));
        }
        if (teacherId != null) {
            specification = specification.and(hasTeacher(teacherId));
        }

        return specification;
    }

    private static Specification<@NonNull Schedule> hasGroup(Long groupId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("group").get("id"), groupId);
    }

    private static Specification<@NonNull Schedule> hasTeacher(Long teacherId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("course").get("teacher").get("id"), teacherId);
    }
}
