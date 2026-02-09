package com.relationshipmanagmentapp.entity_relationshipmanagment.repository;

import com.relationshipmanagmentapp.entity_relationshipmanagment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
