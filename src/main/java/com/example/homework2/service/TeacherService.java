package com.example.homework2.service;


import com.example.homework2.entity.Teacher;
import com.example.homework2.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository){
        this.teacherRepository=teacherRepository;
    }
    public List<Teacher> getAllTeachers(){
        return teacherRepository.findAll();
    }

    public Teacher createTeacher(Teacher teacher){

        if (teacher == null || teacher.getName() == null || teacher.getName().isBlank()) {
            throw new IllegalArgumentException("Teacher name cannot be null or empty");

        }

        return teacherRepository.save(teacher);

    }

}
