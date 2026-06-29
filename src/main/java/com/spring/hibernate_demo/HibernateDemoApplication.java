package com.spring.hibernate_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_demo.dao.StudentDao;
import com.spring.hibernate_demo.entity.Student;

@SpringBootApplication
public class HibernateDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateDemoApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner(StudentDao studentDao) {
        return runner -> {
          createStudent(studentDao);  
//          readStudent(studentDao);
//          queryStudents(studentDao);
//        	queryStudentLastName(studentDao);
//        	updateStudent(studentDao);
//        	deleteStudent(studentDao);
//        	deleteAllStudent(studentDao);
        };
    }

	private void createStudent(StudentDao studentDao) {
		System.out.println("Creating student information...:)) ");
		Student student = new Student("Hermoine", 
										"Granger", 
										"hermoine.granger@kyut.com");
		
		Student student2 = new Student("Ron", 
				"Weasley", 
				"ron.weasley@kyut.com");
		
		System.out.println("Saving the student info...:)) ");
		studentDao.save(student);
		studentDao.save(student2);

		System.out.println("Saved! Generated id: " + student.getId());
		System.out.println("Saved! Generated id: " + student2.getId());

	}
	
	private void readStudent(StudentDao studentDao) {
		System.out.println("Retrieving student id 2..");
		Student student = studentDao.findById(2);
		
		System.out.println("Found student: " + student);
	}
	
	private void queryStudents(StudentDao studentDao) {
		List<Student> students = studentDao.findAll();
		
		for(Student s:students) {
			System.out.println(s);
		}
	}
	
	private void queryStudentLastName(StudentDao studentDao) {
		List<Student> students = studentDao.findByLastName("Granger");
		
		for (Student s : students) {
			System.out.println(s);
		}
	}
	
	private void updateStudent(StudentDao studentDao) {
		System.out.println("Retrieving student id 2..");
		Student student = studentDao.findById(2);

		System.out.println("Found student: " + student);

		System.out.println("Updating student id 2..");
		student.setFirstName("Luna");

		studentDao.update(student);

		System.out.println("Updated student info: " + student);
	}
	
	private void deleteStudent(StudentDao studentDao) {
		
		int id = 2;
		System.out.println("Delete ID: " + id);
		studentDao.delete(id);
		studentDao.delete(3);

		studentDao.delete(4);
		studentDao.delete(5);
		studentDao.delete(6);
		studentDao.delete(7);
		studentDao.delete(8);


	}
	
	private void deleteAllStudent(StudentDao studentDao) {
		System.out.println("Deleting all students...");
		int numRowsDeleted = studentDao.deleteAll();
		System.out.println("Deleted row count: " + numRowsDeleted);
	}
}
