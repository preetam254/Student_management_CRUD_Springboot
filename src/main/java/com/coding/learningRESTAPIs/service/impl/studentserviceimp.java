package com.coding.learningRESTAPIs.service.impl;

import com.coding.learningRESTAPIs.DTO.AddStudentRequestDto;
import com.coding.learningRESTAPIs.DTO.StudentDto;
import com.coding.learningRESTAPIs.Entity.student;
import com.coding.learningRESTAPIs.Repository.StudentRepository;
import com.coding.learningRESTAPIs.service.studentservice;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class studentserviceimp implements studentservice {


    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public void deleteAStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by id" + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<student> students = studentRepository.findAll();
        return students.
                stream()
                .map(student -> modelMapper.map(student,StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createnewstudent(AddStudentRequestDto addStudentRequestDto) {
        student newstudent = modelMapper.map(addStudentRequestDto,student.class);
        student Student = studentRepository.save(newstudent);
        return modelMapper.map(Student,StudentDto.class);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        modelMapper.map(addStudentRequestDto, student);
        student = studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        updates.forEach((field,value) -> {
            switch(field) {
                case "name" : student.setName((String) value);
                break;
                case "email": student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        student sevestudent = studentRepository.save(student);
        return modelMapper.map(sevestudent,StudentDto.class);
    }
}

