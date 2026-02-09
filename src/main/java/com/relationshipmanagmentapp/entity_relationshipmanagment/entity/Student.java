package com.relationshipmanagmentapp.entity_relationshipmanagment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private  String email;
    private int age;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="profile_id")
    private  StudentProfile profile;

    @OneToMany(
            mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Course> course=new ArrayList<>();
}
