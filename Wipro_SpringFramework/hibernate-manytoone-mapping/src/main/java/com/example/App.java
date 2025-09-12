package com.example;


import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.model.Course;
import com.example.model.Student;
import com.example.util.HibernateUtil;

public class App 
{
	public static void main( String[] args )
	{
		// to obtain/get the session from sessionfactory (It can be multiple session based on multiple services or work)
		Session session = HibernateUtil.getSessionFactory().openSession();

		// To create a  transaction ( Transient + Persistent) -- Transient when you do not to reflect and save in backend  but persistent to save into a backend
		Transaction tx = session.beginTransaction();
		Course c1 = new Course("HTML");
		Course c2 = new Course("CSS");

		Student s1 =  new Student("Shashi");
		Student s2 =  new Student("Ranjan");
		Student s3=  new Student("Sharma");

		s1.addCourse(c1);
		s1.addCourse(c2);
		
		s2.addCourse(c2);
		
		s3.addCourse(c1);
		
		
		session.persist(s1);
		session.persist(s2);
		session.persist(s3);
		tx.commit();
		
//		Student s4 = session.get(Student.class, 2l);
//		System.out.println("Student Details:- "+s4.getName());
//		s1.getCourses().forEach(c->System.out.println("Coursed enrolled in:- "+c.getTitle()));
//		System.out.println(s1);
		
		Course course = session.get(Course.class, 2l);
		System.out.println("Student Details:- "+course.getTitle());
		course.getStudent().forEach(c->System.out.println("The Students are enrolled :- "+c.getName()));
//		System.out.println(course);
		
		
	}
}

