package com.example.homework2.service;

import com.example.homework2.entity.Student;
import com.example.homework2.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents(){
        //List<Student> list = studentRepository.findAll();return list;
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        if (studentRepository.existsById(id)) {
            return studentRepository.findById(id).get();
        }
        return null;
    }

    //public Student createStudent(Student student) {
    //    return studentRepository.save(student);
    //}
    public Student createStudent(Student student){
        //Ai suggestion:if return null-> Controller get null->controller handle
        if (student == null || student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name cannot be null or empty");
            }
        return studentRepository.save(student);
    }


    public Student updateStudent(Long id, Student student) {
        if (!studentRepository.existsById(id)) {
            return null;
        }

        Student old = studentRepository.findById(id).get();

        if (student.getName() != null && !student.getName().equals("")) {
            old.setName(student.getName());
        }

        if (student.getEmail() != null) {
            old.setEmail(student.getEmail());
        }

        return studentRepository.save(old);
    }

    //
    public void deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        }
    }


}
