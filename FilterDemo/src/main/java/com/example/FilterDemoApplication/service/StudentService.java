package com.example.FilterDemoApplication.service;

import com.example.FilterDemoApplication.dto.Student;
import com.example.FilterDemoApplication.dto.StudentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class StudentService {

    public StudentResponseDto createStudent(Student student)
    {
        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(student.getName());
        responseDto.setMessage("Student saved successfully");

        return responseDto;
    }
}
