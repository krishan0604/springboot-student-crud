package com.krishan.ProjectPracties.service;

import com.krishan.ProjectPracties.dto.AddStudentDto;
import com.krishan.ProjectPracties.dto.StudentDto;
import org.jspecify.annotations.Nullable;


import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);

     StudentDto addStudents(AddStudentDto addStudentDto);

    void deleteStudentsByid(Long id);

     StudentDto updateStudent(Long id, AddStudentDto addStudentDto);

     StudentDto updatePartialStudent(Long id, Map<String, Object> update);
}