package com.example.homework2.entity;

import jakarta.persistence.*;

@Entity
@Table(name="teachers")

public class Teacher {
    //primary key

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String subject;

    public Teacher() {}

    //getter

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSubject() {
        return subject;
    }

    //setter
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
