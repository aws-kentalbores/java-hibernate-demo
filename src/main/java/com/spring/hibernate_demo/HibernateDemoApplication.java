package com.spring.hibernate_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_demo.dao.AppDao;
import com.spring.hibernate_demo.dao.StudentDao;
import com.spring.hibernate_demo.entity.Course;
import com.spring.hibernate_demo.entity.Instructor;
import com.spring.hibernate_demo.entity.InstructorDetail;
import com.spring.hibernate_demo.entity.Review;
import com.spring.hibernate_demo.entity.Student;

@SpringBootApplication
public class HibernateDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateDemoApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner(AppDao app) {
	    return runner -> {
	        //createStudent(studentDao);
	        //readStudent(studentDao);
	        //queryStudents(studentDao);
	        //queryStudentLastName(studentDao);
	        //updateStudent(studentDao);
	        //deleteStudent(studentDao);
	        //deleteAllStudent(studentDao);
	        
	        //createInstructor(app);
	        //findInstructor(app);
	        //deleteInstructor(app);
	        //updateInstructor(app);
	        
	        //findInstructorDetail(app);
	        //deleteInstructorDetail(app);
	        
	        //createInstructorWithCourses(app);
	        //findInstructorWithCourses(app);
	        //findCoursesForInstructor(app);
	        //findInstructorWithCoursesJoinFetch(app);
	        //createCourseAndReviews(app);
	        //retrieveCourseAndReviews(app);
	        //deleteCourseAndReviews(app);
	        //createCourseAndStudents(app);
	        //findCourseAndStudents(app);
	        //findStudentAndCourses(app);
	        //addMoreCoursesForStudent(app);
	        //deleteCourseById(app);
	        //deleteStudent(app);
	    };
	}
	
	private void createStudent(StudentDao studentDao) {
	    System.out.println("Creating student information... ");
	    Student student = new Student("Light1",
	            "Yagami1",
	            "light.yagami@examplecom1");
	    
	    System.out.println("Saving student information... ");
	    studentDao.save(student);
	    
	    System.out.println("Saved! Generated id: " + student.getId());
	}
	private void readStudent(StudentDao studentDao) {
	    
	    System.out.println("Retrieving student id 2... ");
	    Student student = studentDao.findById(2);
	    
	    System.out.println("Found the student: " + student);
	}
	private void queryStudents(StudentDao studentDao) {
	    
	    List<Student> students = studentDao.findAll();
	    
	    for(Student s:students) {
	        System.out.println(s);
	    }
	}
	private void queryStudentLastName(StudentDao studentDao) {
	    
	    List<Student> students = studentDao.findByLastName("Yagami");
	    
	    for(Student s : students) {
	        System.out.println(s);
	    }
	}
	private void updateStudent(StudentDao studentDao) {
	    int id = 1;
	    System.out.println("Student ID: " + id);
	    Student student = studentDao.findById(id);
	    
	    System.out.println("Updating student name... ");
	    student.setFirstName("Dark");
	    
	    studentDao.update(student);
	    
	    System.out.println("Updated student information: " + student);
	}
	private void deleteAllStudent(StudentDao studentDao) {
	    System.out.println("Deleting all student information... ");
	    int rowsDeleted = studentDao.deleteAll();
	    System.out.println("Number of deleted rows: " + rowsDeleted);
	}
	private void createInstructor(AppDao app) {
	    Instructor ins = new Instructor("Vicky",
	            "Magtanggol",
	            "vicky.mags@example.com");
	    InstructorDetail deets = new InstructorDetail("Math",
	            "Solving Problems");
	    
	    ins.setInstructorDetailId(deets);
	    
	    System.out.println("Information saved!");
	    app.save(ins);
	}
	private void findInstructor(AppDao app) {
	    int id = 1;
	    System.out.println("Find id: " + id);
	    
	    Instructor ins = app.findById(id);
	    
	    System.out.println("Instructor: " + ins);
	    System.out.println("Details: " + ins.getInstructorDetailId().getHobby());
	}
	private void deleteInstructor(AppDao app) {
	    int id = 1;
	    System.out.println("Delete id: " + id);
	    
	    app.deleteInstructorById(id);
	    System.out.println("Deleted successfully!");
	}
	private void findInstructorDetail(AppDao app) {
	    int id = 2;
	    InstructorDetail inDeets = app.findInstructorDetailById(id);
	    
	    System.out.println("Details: " + inDeets);
	    System.out.println("Instructor: " + inDeets.getInstructor());
	}
	private void deleteInstructorDetail(AppDao app) {
	    int id = 4;
	    System.out.println("Delete id: " + id);
	    
	    app.deleteInstructorDetail(id);
	    System.out.println("Deleted Successfully!");
	}
	private void createInstructorWithCourses(AppDao app) {
	    Instructor ins = new Instructor("dddd", 
	            "Kent",
	            "peri.winkle@example.com");
	    InstructorDetail deets = new InstructorDetail("Science",
	            "Sprinkling Dust");
	    
	    ins.setInstructorDetailId(deets);
	    
	    Course course1 = new Course("Math");
	    Course course2 = new Course("Science");
	    
	    ins.add(course1);
	    ins.add(course2);
	    
	    System.out.println("Courses Saved: " + ins.getCourses());
	    app.save(ins);
	}
	private void findInstructorWithCourses(AppDao app) {
	    int id = 2;
	    System.out.println("Find instructor id: " + id);
	    
	    Instructor ins = app.findById(id);
	    
	    System.out.println("Instructor: " + ins);
	    System.out.println("Courses: " + ins.getCourses());
	    
	}
	private void findCoursesForInstructor(AppDao app) {
	    int id = 7;

    	 // find the instructor
    	 System.out.println("Find instructor id: " + id);
    	 Instructor ins = app.findById(id);
    
    	 System.out.println("Instructor: " + ins);
    
    	 //find courses for instructor
    	 System.out.println("Courses from id:" + id);
    	 List<Course> courses = app.findCoursesByInstructorId(id);
    
    	 // associate the objects
    	 ins.setCourses(courses);
    
    	 // get the courses
    	 System.out.println(ins.getCourses());
	}
	private void findInstructorWithCoursesJoinFetch(AppDao app) {
	    int id = 7;
	    System.out.println("Find instructor id: " + id);

	    Instructor ins = app.findInstructorByIdJoinFetch(id);

	    System.out.println("Instructor: " + ins);
	    System.out.println("Courses: " + ins.getCourses());

	}
	private void updateInstructor(AppDao app) {
	    int id = 4;
	    System.out.println("Find instructor id: " + id);

	    Instructor ins = app.findById(id);

	    // change instructor's data
	    ins.setLastName("Cosma");

	    // update the data
	    System.out.println("Updated!");
	    app.update(ins);

	}
	private void deleteInstructorOnly(AppDao app) {
	    int id = 3;
	    System.out.println("Delete instructor: " + id);
	    app.deleteInstructorById(id);
	    System.out.println("Deleted successfully!");
	}
	private void createCourseAndReviews(AppDao app) {
	    // create a course
	    Course course = new Course("How to Speed Run Spring in 1 Day");
	    // add some reviews
	    course.addReview(new Review("Great speed 2x...loved it!!!"));
	    course.addReview(new Review("I wanted the speed 0.75x :(("));
	    course.addReview(new Review("Hoping to do a speed of 3x :D. Anyways, nice!"));

	    // save the course
	    System.out.println("Course saved!");
	    app.save(course);
	}
	private void retrieveCourseAndReviews(AppDao app) {
	    int id = 6;
	    System.out.println("Get course and reviews from id: " + id);
	    // get the course and reviews
	    Course course = app.findCourseAndReviewsByCourseId(id);

	    // print the course
	    System.out.println(course);

	    // print the reviews
	    System.out.println(course.getReview());
	}
	private void deleteCourseAndReviews(AppDao app) {
	    int id =7;
	    System.out.println("Delete course: " + id);
	    app.deleteCourseByID(id);
	    System.out.println("Deleted successfully!");
	}
	private void createCourseAndStudents(AppDao app) {
	    // create a course
	    Course course = new Course("How to Be A FullStack Dev in Half A Day");

	    // create the students
	    Student student1 = new Student("Light", "Yagami", "light.yagami@example.com");
	    Student student2 = new Student("Leslie", "Andrews", "leslie.andrews@example.com");

	    // add student to the course
	    course.addStudent(student1);
	    course.addStudent(student2);

	    // save the course and associated students
	    app.save(course);
	    System.out.println("Successfully enrolled!");
	}
	private void findCourseAndStudents(AppDao app) {
	    int id = 13;
	    Course course = app.findCourseAndStudentByCourseId(id);

	    System.out.println("Course: " + course);
	    System.out.println("Students: " + course.getStudents());
	}
	private void findStudentAndCourses(AppDao app) {
	    int id = 7;
	    Student student = app.findStudentAndCoursesByStudentId(id);

	    System.out.println("Student: " + student);
	    System.out.println("Courses: " + student.getCourses());
	}
	private void addMoreCoursesForStudent(AppDao app) {
	    int id = 12;
	    Student student = app.findStudentAndCoursesByStudentId(id);

	    Course course1 = new Course("How to Test without Running Application");
	    Course course2 = new Course("How to Develop without Computer");
	    Course course3 = new Course("How to Be a Legit Developer");

	    student.addCourse(course1);
	    student.addCourse(course2);
	    student.addCourse(course3);

	    System.out.println("Succesffuly enrolled to new courses!");

	    app.update(student);
	}
	private void deleteCourseById(AppDao app) {
	    int id = 18;
	    System.out.println("Delete course: " + id);
	    app.deleteCourseByID(id);
	    System.out.println("Deleted successfully");
	}
	private void deleteStudent(AppDao app) {
	    int id = 13;
	    System.out.println("Delete student: " + id);

	    app.deleteStudentById(id);
	    System.out.println("Deleted successfully!");
	}
	
}
