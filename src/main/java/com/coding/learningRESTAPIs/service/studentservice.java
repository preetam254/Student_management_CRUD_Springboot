package com.coding.learningRESTAPIs.service;

import com.coding.learningRESTAPIs.DTO.AddStudentRequestDto;
import com.coding.learningRESTAPIs.DTO.StudentDto;

import java.util.List;
import java.util.Map;

public interface studentservice {


    List<StudentDto> getAllStudents();
         public StudentDto getStudentById(Long id);

    StudentDto createnewstudent(AddStudentRequestDto addStudentRequestDto);
    void deleteAStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String,Object> updates);
}
