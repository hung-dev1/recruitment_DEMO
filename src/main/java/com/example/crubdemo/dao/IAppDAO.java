package com.example.crubdemo.dao;

import com.example.crubdemo.entity.Instructor;
import com.example.crubdemo.entity.InstructorDetail;
import org.springframework.stereotype.Repository;

@Repository
public interface IAppDAO {
    void save(Instructor theInstructor);
     boolean find(Instructor theInstructor);
     boolean existsByEmail(String email);
     Instructor findInstructorById(int theId);
     void deleteInstructorById(int theId);
     InstructorDetail findInstructorDetailById(int theId);

     void deleteInstructorDetailById(int theId);

}
