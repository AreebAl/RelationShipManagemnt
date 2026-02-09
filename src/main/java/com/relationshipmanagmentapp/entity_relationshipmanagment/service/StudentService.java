package com.relationshipmanagmentapp.entity_relationshipmanagment.service;

import com.relationshipmanagmentapp.entity_relationshipmanagment.entity.Course;
import com.relationshipmanagmentapp.entity_relationshipmanagment.entity.Student;
import com.relationshipmanagmentapp.entity_relationshipmanagment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student createStudent(Student student){
        for(Course course:student.getCourse()){
           course.setStudent(student);
        }
        return studentRepository.save(student);
    }

    public List<Student> getAllStudent(){
        return  studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return  studentRepository.findById(id).orElseThrow(()->new RuntimeException("Studnet not found"));
    }

    public Student updateStudent(Long id,Student student){
        Student existing=getStudentById(id);
        existing.setName(student.getName());
        existing.setAge(student.getAge());
        existing.setEmail(student.getEmail());

        existing.getProfile().setAddress(
                student.getProfile().getAddress());
        existing.getProfile().setPhoneNumber(student.getProfile().getPhoneNumber());

        //logic to add or update new course
        for(Course course:student.getCourse()){
            course.setStudent(existing);
        }

        return studentRepository.save(student);
    }


    public void deleteStudent(Long id){
        Student student=getStudentById(id);
        studentRepository.delete(student);
    }
}
