package com.example.CourseRegisterationSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseEntrolled {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int enrollId;
    private String name;
    private String email;
    private String courseName;


    public CourseEntrolled(String name, String email, String courseName) {
        this.name = name;
        this.email = email;
        this.courseName = courseName;
    }



}
