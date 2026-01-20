package com.example.StudentManagementsystem.controller;

import com.example.StudentManagementsystem.model.studentmodel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import service.studentservice;

@RestController
public class studentcontroller {
    private final studentservice service;

    public studentcontroller(studentservice service){
        this.service= service;

    }
    // create function API

    @PostMapping("add-student/")
    public studentmodel addStudent(@RequestBody studentmodel student){
        return service.addStudent(student);
    }
}

