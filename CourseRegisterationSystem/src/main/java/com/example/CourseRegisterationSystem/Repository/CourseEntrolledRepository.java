package com.example.CourseRegisterationSystem.Repository;

import com.example.CourseRegisterationSystem.Model.CourseEntrolled;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseEntrolledRepository extends JpaRepository<CourseEntrolled,Integer> {

}
