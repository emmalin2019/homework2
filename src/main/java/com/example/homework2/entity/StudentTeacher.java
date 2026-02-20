package com.example.homework2.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "student_teacher")

public class StudentTeacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public StudentTeacher (){}

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;


    //getter
    public Long getId() {
        return id;
    }


    public Student getStudent() {
        return student;
    }

    public Teacher getTeacher(){
        return teacher;
    }


    //setter
    public void setId(Long id) {
        this.id = id;
    }


    public void setStudent(Student student) {
        this.student = student;
    }

    public void setTeacher(Teacher teacher){
        this.teacher = teacher;
    }

}
