package com.example.CourseRegisterationSystem.Controller;

import com.example.CourseRegisterationSystem.Model.Course;
import com.example.CourseRegisterationSystem.Model.CourseEntrolled;
import com.example.CourseRegisterationSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://127.0.0.1:5500"})
@RestController
public class CourseController {
    @Autowired
    CourseService service;

    @GetMapping("/courses")
    public List<Course> getCourse(){
        return service.getCourse();

    }



    @GetMapping("/course/enrolled")
    public List<CourseEntrolled> getCourseEnrolled() {
        return service.getCourseEntrolled();
    }
    @PostMapping("/course/register")
    public String addCourseRegister(@RequestParam("name") String name,@RequestParam("email") String email,@RequestParam("courseName") String courseName){
        return service.addCourseRegister(name,email,courseName);
    }
}
