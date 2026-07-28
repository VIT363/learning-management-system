package com.vitzemtsov.learningmanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @ManyToMany(mappedBy = "students")
    @JsonIgnore
    private Set<Group> groups = new HashSet<>();

    public void addGroup(Group group) {
        groups.add(group);
        group.getStudents().add(this);
    }

    public void removeGroup(Group group) {
        if (groups.remove(group)) {
            group.getStudents().remove(this);
        }
    }
}
