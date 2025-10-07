package com.example.CourseRegisterationSystem.Service;

import com.example.CourseRegisterationSystem.Model.Course;
import com.example.CourseRegisterationSystem.Model.CourseEntrolled;
import com.example.CourseRegisterationSystem.Repository.CourseEntrolledRepository;
import com.example.CourseRegisterationSystem.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRepository repository;
    @Autowired
    CourseEntrolledRepository courseRepository;


    public List<Course> getCourse() {
        return repository.findAll();

    }

    public List<CourseEntrolled> getCourseEntrolled(){
        return courseRepository.findAll();

    }

    public String addCourseRegister(String name, String email, String courseName) {
        CourseEntrolled courseEntrolled=new CourseEntrolled(name,email,courseName);
        courseRepository.save(courseEntrolled);
        return "SuccessFully Entrolled ";
    }
}
