package com.example.StudentManagement.controller;


import com.example.StudentManagement.controller.model.Student;
import com.example.StudentManagement.repository.StudentRepository;
import com.example.StudentManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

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
        studentService.addStudent(student);
          return "student added successfully";
    }

    @GetMapping("/getstudentlist")
    public List<Student> getStudentList(){
        List<Student> studentList = studentService.getStudents();
        return studentList;
    }

    @PutMapping("/updateStudentPhoneNumber")
        public String updateStudentPhoneNumber(@RequestParam int id,@RequestParam int newPhoneNumber){
           Student student= studentService.updateStudentPhoneNumber(id, newPhoneNumber);
             return "student phone number updated successfully";
    }
    }



