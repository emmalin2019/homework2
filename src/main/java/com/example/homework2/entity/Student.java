package com.example.homework2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")


public class Student {
    //PRIMARY KEY
    @Id
    //AI debug:When Hibernate performs an insert operation,
    //it will treat it as "you need to provide the id yourself",
    // resulting in the id being null → insertion failed → 500.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String className;

    public Student() {}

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

    public String getClassName() {
        return  className;
    }


    //setter
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setClassName(String className) {
        this.className = className;
    }

}

