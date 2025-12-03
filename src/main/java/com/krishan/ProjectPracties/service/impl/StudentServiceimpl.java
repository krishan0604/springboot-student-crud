package com.krishan.ProjectPracties.service.impl;

import com.krishan.ProjectPracties.dto.AddStudentDto;
import com.krishan.ProjectPracties.dto.StudentDto;
import com.krishan.ProjectPracties.entity.Student;
import com.krishan.ProjectPracties.repository.StudentRepository;
import com.krishan.ProjectPracties.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentServiceimpl implements StudentService {

    private StudentRepository studentRepository;
    private ModelMapper modelMapper;

    public StudentServiceimpl(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();

    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT NOT FOUND"));

        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto addStudents(AddStudentDto addStudentDto) {

        Student newStudent=modelMapper.map(addStudentDto,Student.class);
        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentsByid(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("student does not exists by id"+id);

        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentDto addStudentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT NOT FOUND"+id));
        modelMapper.map(addStudentDto,student);
       student = studentRepository.save(student);
       return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> update) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("STUDENT NOT FOUND"+id));
       update.forEach((field,value) ->{
           switch (field){
               case "name":student.setName((String) value);
               break;
               case "email":student.setEmail((String) value);
               break;

               default:
                   throw new IllegalArgumentException("field is not supported");
           }
        });
       Student savestudent=studentRepository.save(student);
       return modelMapper.map(savestudent,StudentDto.class);
    }


}
