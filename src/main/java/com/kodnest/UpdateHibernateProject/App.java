package com.kodnest.UpdateHibernateProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction tran = session.beginTransaction();
        
        System.out.println("Enter id to update: ");
        Students obj = session.get(Students.class, sc.nextInt());
        
        if(obj != null) {
        	System.out.println("Enter name to update");
        	String name = sc.next();
        	System.out.println("Enter mail to update");
        	String email = sc.next();
        	obj.setName(name);
        	obj.setEmail(email);
        	session.merge(obj);
        } else {
        	System.out.println("Student doesn't exixt");
        }
        
        tran.commit();
        session.close();
        factory.close();
        sc.close();
    }
}
