package com.klef.fsad.exam.Client;

import java.util.Scanner;

import com.klef.fsad.exam.Client.Course;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		ClientDemo controller = new ClientDemo();
		controller.addCourse();
		// controller.displayCourse();
	}

	public void addCourse() 
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Course c = new Course();
		c.setName("Java");
		c.setDescription("Core Java Course");
		c.setStatus("Active");

		Transaction t = session.beginTransaction();

		session.persist(c);   // INSERT

		t.commit();

		System.out.println("Course Inserted Successfully");
		System.out.println("Generated ID = " + c.getId());

		session.close();
		sf.close();
	}

	public void displayCourse()
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Course Id:");
		int id = sc.nextInt();

		Course c = session.find(Course.class, id);

		if(c != null)
		{
			System.out.println("ID = " + c.getId());
			System.out.println("Name = " + c.getName());
			System.out.println("Description = " + c.getDescription());
			System.out.println("Status = " + c.getStatus());
		}
		else
		{
			System.out.println("Course ID Not Found");
		}

		session.close();
		sc.close();
		sf.close();
	}
}