package com.krishan.ProjectPracties.controller;

import com.krishan.ProjectPracties.dto.AddStudentDto;
import com.krishan.ProjectPracties.dto.StudentDto;
import com.krishan.ProjectPracties.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
//    public List<StudentDto> getAllStudents() {
       public ResponseEntity<List<StudentDto>>getAllStudents(){
//        return studentService.getAllStudents();
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }
    @PostMapping("/addstudents")
    public ResponseEntity<StudentDto> addStudents(@RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudents(addStudentDto));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void>deleteStudentsByid(@PathVariable Long id){
        studentService.deleteStudentsByid(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentDto>updateStudent(@PathVariable Long id,@RequestBody AddStudentDto addStudentDto){

        return ResponseEntity.ok(studentService.updateStudent(id,addStudentDto));
    }
    @PatchMapping("/updatepart/{id}")
    public ResponseEntity<StudentDto>updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> update){
        return ResponseEntity.ok(studentService.updatePartialStudent(id,update));
    }
}
