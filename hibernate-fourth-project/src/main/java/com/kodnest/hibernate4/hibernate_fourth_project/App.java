package com.kodnest.hibernate4.hibernate_fourth_project;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//    	Step1 and Step2
    	Scanner sc = new Scanner(System.in);
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    
//    	Open Session
    	Session session = sessionFactory.openSession();
    
//    	Begin Transaction
    	Transaction transaction = session.beginTransaction();
    	
//    	Perform Operations
    	System.out.println("Enter the id to update: ");
    	int id = sc.nextInt();
    	
    	Student obj = session.get(Student.class, id);
    	
    	if (obj != null) {
    		System.out.println("Enter the Name, Marks, Email to update.");
    		String name = sc.next();
    		int marks = sc.nextInt();
    		String email = sc.next();
    		obj.setName(name);
    		obj.setEmail(email);
    		obj.setMarks(marks);
    		transaction.commit();
    		System.out.println("Updated Result: " + obj);
    	} else {
    		System.out.println("Student with id " + id +  "does not exist");
    	}
    	
    	session.close();
    	sessionFactory.close();
    }
}
