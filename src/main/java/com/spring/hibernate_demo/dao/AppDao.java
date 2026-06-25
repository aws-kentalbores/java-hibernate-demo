package com.spring.hibernate_demo.dao;

import java.util.List;

import com.spring.hibernate_demo.entity.Course;
import com.spring.hibernate_demo.entity.Instructor;
import com.spring.hibernate_demo.entity.InstructorDetail;
import com.spring.hibernate_demo.entity.Student;

public interface AppDao {
    
    void save(Instructor theInstructor);
    Instructor findById (int id);
//    List<Student> findAll();
//    List<Student> findByLastName(String lastname);
//    void update(Student theStudent);
    void deleteInstructorById(int id);
//    int deleteAll();
    
    InstructorDetail findInstructorDetailById(int id);
    void deleteInstructorDetail(int id);
    
    List<Course> findCoursesByInstructorId(int id);
    Instructor findInstructorByIdJoinFetch(int id);
    void update(Instructor ins);
    
    void save(Course course);
    Course findCourseAndReviewsByCourseId(int theId);
    
    void deleteCourseByID(int id);
    Course findCourseAndStudentByCourseId(int theId);
    Student findStudentAndCoursesByStudentId(int theId);
    void update(Student student);
    void deleteStudentById(int theId);

}
