package com.example.StudentManagement.controller;


import com.example.StudentManagement.controller.model.Student;
import com.example.StudentManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    StudentRepository studentRepository;

    @GetMapping("/home")
    public String displayName() {
        return "welcome to my home page";
    }

    @GetMapping("/cart")
    public String displayCart() {
        return "welcome to my cart page";
    }

    @PostMapping("/addStudent")
    public String addStudent(@RequestBody Student student ) {
          studentRepository.save(student);
          return "student added successfully";
    }

}
