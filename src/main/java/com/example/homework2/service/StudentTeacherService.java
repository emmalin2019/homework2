package com.example.homework2.service;

import com.example.homework2.entity.StudentTeacher;
import com.example.homework2.entity.Teacher;
import com.example.homework2.repository.StudentRepository;
import com.example.homework2.repository.StudentTeacherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentTeacherService {
    private final StudentTeacherRepository studentTeacherRepository;
    private final StudentRepository studentRepository;

    public StudentTeacherService(StudentTeacherRepository studentTeacherRepository,
                                 StudentRepository studentRepository) {
        this.studentTeacherRepository = studentTeacherRepository;
        this.studentRepository = studentRepository;
    }

    public List<Teacher> getTeachersByStudentId(Long studentId) {

        //
        if (!studentRepository.existsById(studentId)) {
            //ai debug return null;
            return new ArrayList<>();
        }

        //
        List<StudentTeacher> relations = studentTeacherRepository.findByStudent_Id(studentId);

        //
        List<Teacher> teachers = new ArrayList<>();
        //
        for (StudentTeacher st : relations) {
            teachers.add(st.getTeacher());
        }

        return teachers;
    }



}
