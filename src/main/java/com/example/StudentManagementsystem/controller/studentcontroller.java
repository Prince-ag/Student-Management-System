package com.example.StudentManagementsystem.controller;

import com.example.StudentManagementsystem.model.studentmodel;
import org.springframework.web.bind.annotation.*;
import service.studentservice;

import java.util.List;

@RestController
public class studentcontroller {
    private final studentservice service;

    public studentcontroller(studentservice service){
        this.service = service;
    }
    // create function API

    @PostMapping("add-student/")
    public studentmodel addStudent(@RequestBody studentmodel student) {
        return service.addStudent(student);
    }

    @GetMapping("/students")
    public List<studentmodel> getStudents() {
        return service.getStudents();
    }

    @PostMapping("/update/{id}")
    public studentmodel updateStudent(@PathVariable String id, @RequestBody studentmodel student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/delete/{id}")
    public studentmodel deleteStudent(@PathVariable String id) {
        return service.deleteStudent(id);
    }
}

