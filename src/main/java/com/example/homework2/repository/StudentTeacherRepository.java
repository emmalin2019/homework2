package com.example.homework2.repository;

import com.example.homework2.entity.StudentTeacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentTeacherRepository extends JpaRepository<StudentTeacher,Long> {
    //ai debug -> student_id
    List<StudentTeacher> findByStudent_Id(Long studentId);
}
