package com.relationshipmanagmentapp.entity_relationshipmanagment.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String courseName;
    private  int duration;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
