package com.example.StudentManagement.service;
//it will revice the data from the controller and will process the data and then it will send the data to the repository to save the data in the database

import com.example.StudentManagement.controller.model.Student;
import com.example.StudentManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public String addStudent( Student student ) {
        studentRepository.save(student);
        return "student added successfully";
    }

    public List<Student> getStudents(){
       List<Student> studentList = studentRepository.findAll();// list of student
         return studentList;
    }

    public Student updateStudentPhoneNumber(int id, int newPhoneNumber) {

       Student student = studentRepository.studentId(id);
       student.setPhoneNumber(newPhoneNumber);
        return studentRepository.save(student);

    }
}
