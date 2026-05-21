package com.example.crubdemo;

import com.example.crubdemo.dao.IAppDAO;
import com.example.crubdemo.entity.Instructor;
import com.example.crubdemo.entity.InstructorDetail;
import org.hibernate.type.format.JsonDocumentItemType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import java.beans.BeanProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class CrubdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrubdemoApplication.class, args);
	}


	@Bean
	public CommandLineRunner commandLineRunner(IAppDAO appDAO) {
          return runner -> {
			  deleteInstructorDetail(appDAO);
		  };
	}

	private void deleteInstructorDetail(IAppDAO appDAO) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter Instructor's ID: ");
		int id = scanner.nextInt();
		System.out.println("Finding Instructor by ID" + id);
		appDAO.deleteInstructorDetailById(id);


	}

	private void findInstructor(IAppDAO appDAO) {
	    Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Intructor's Id");
		int theid = scanner.nextInt();
		System.out.println("Finding instructor by id " + theid);

		Instructor tempInstructor = appDAO.findInstructorById(theid);

		System.out.println("tempInstructor = " + tempInstructor);
		System.out.println("the associated instructorDetail only:" + tempInstructor.getInstructorDetail());
	}

	private void findInstructorDetail(IAppDAO appDAO) {
	    Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Intructor's Id");
		int theid = scanner.nextInt();
		System.out.println("Finding instructor by id " + theid);
		InstructorDetail instructorDetail = appDAO.findInstructorDetailById(theid);
		System.out.println("instructorDetail = " + instructorDetail);
		System.out.println("instructor = + " + instructorDetail.getTheInstructor());
	}

	private void deleteInstructor(IAppDAO appDAO) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Intructor's Id");
		int theid = scanner.nextInt();
		System.out.println("Deleting instructor by id " + theid);
		appDAO.deleteInstructorById(theid);
		System.out.println("!Done");
	}

	private void createInstructor(IAppDAO appDAO) {
		 Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter your instructor's name: ");
		 String firstName = scanner.next();
		System.out.println("Please enter your instructor's last name: ");
		 String lastName = scanner.next();
		System.out.println("Please enter your instructor's email: ");
		 String email = scanner.next();
		Instructor instructor = new Instructor(firstName, lastName, email);
		 if(appDAO.find(instructor)) {
			 System.out.println("Instructor already exists!");
		 } else {
			 InstructorDetail instructorDetail = createInstructor_details();
			 instructor.setInstructorDetail(instructorDetail);
			 appDAO.save(instructor);
			 System.out.println("Instructor created!");
		 }
	}

	private InstructorDetail createInstructor_details() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter your instructor's youtube channel: ");
		String youtubeChannel = scanner.next();
		System.out.println("Please enter your instructor's hobby: ");
		String hobby = scanner.next();
		InstructorDetail instructorDetail = new InstructorDetail(youtubeChannel, hobby);
		return  instructorDetail;
	}

}
