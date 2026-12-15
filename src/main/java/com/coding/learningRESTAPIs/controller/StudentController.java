package com.coding.learningRESTAPIs.controller;

import com.coding.learningRESTAPIs.DTO.AddStudentRequestDto;
import com.coding.learningRESTAPIs.DTO.StudentDto;
import com.coding.learningRESTAPIs.service.studentservice;
import jakarta.validation.Valid;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
//@NoArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final studentservice Studentservice;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent() {
        //return ResponseEntity.status(HttpStatusCode.OK).body(Studentservice.getAllStudents());
        return ResponseEntity.ok(Studentservice.getAllStudents());
    }
    @GetMapping("{id}")
    public ResponseEntity<StudentDto> getStudentBYId(@PathVariable Long id){
        return ResponseEntity.ok(Studentservice.getStudentById(id));
    }
    @PostMapping
    public ResponseEntity<StudentDto> createnewstudent(@RequestBody @Valid  AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(Studentservice.createnewstudent(addStudentRequestDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id){
        Studentservice.deleteAStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(Studentservice.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(Studentservice.updatePartialStudent(id,updates));
    }
        }
