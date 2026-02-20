package com.example.homework2.controller;

import com.example.homework2.entity.Student;
import com.example.homework2.entity.Teacher;
import com.example.homework2.service.StudentService;
import com.example.homework2.service.StudentTeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class StudentController {
    private final StudentService studentService;
    private final StudentTeacherService studentTeacherService;

    public StudentController(StudentService studentService,StudentTeacherService studentTeacherService){
        this.studentService=studentService;
        this.studentTeacherService=studentTeacherService;
    }

    @GetMapping

    public List<Student> getAllStudents(){
        return studentService.getAllStudents();

    }

    @PostMapping
    public Student createStudent(@RequestBody Student student ) {
        return studentService.createStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

    @GetMapping("/{id}/teachers")
    public List<Teacher> getTeachersByStudentId(@PathVariable Long id) {
        return studentTeacherService.getTeachersByStudentId(id);
    }


}
