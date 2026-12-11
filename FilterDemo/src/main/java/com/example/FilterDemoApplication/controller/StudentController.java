package com.example.FilterDemoApplication.controller;

import com.example.FilterDemoApplication.dto.Student;
import com.example.FilterDemoApplication.dto.StudentResponseDto;
import com.example.FilterDemoApplication.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student)
    {
        StudentResponseDto dto = studentService.createStudent(student);
        return ResponseEntity.ok(dto);
    }
}
