package com.cybersoft.baitapSpringboostJPA.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "students")
public class Student {
    @Id
    private int id;
    private String name;
    private String email;
    private String major;

}
