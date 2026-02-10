package com.relationshipmanagmentapp.entity_relationshipmanagment.controller;

import com.relationshipmanagmentapp.entity_relationshipmanagment.entity.Student;
import com.relationshipmanagmentapp.entity_relationshipmanagment.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private  final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return  studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getAll(){
        return  studentService.getAllStudent();
    }

    @GetMapping("{/id}")
    public Student getStudentById(@PathVariable Long id){
        return  studentService.getStudentById(id);
    }


    @PutMapping("{/id}")
    public Student updateStudent(@PathVariable Long id,@RequestBody Student student){
        return  studentService.updateStudent(id,student);
    }

    @DeleteMapping("{/id}")
    public String delete(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "student and profile deleted succesfully";
    }
}
