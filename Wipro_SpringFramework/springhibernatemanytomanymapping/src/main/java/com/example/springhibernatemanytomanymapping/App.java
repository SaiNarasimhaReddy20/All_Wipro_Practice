package com.example.springhibernatemanytomanymapping;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.springhibernatemanytomanymapping.service.StudentService;
import com.example.springhibernatemanytomanymapping.Config.AppConfig;
import com.example.springhibernatemanytomanymapping.entity.Courses;
import com.example.springhibernatemanytomanymapping.entity.Student;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        
	    
        StudentService service =  ctx.getBean(StudentService.class);
        Student student = new Student("Sai");
        student.addCourse(new Courses("python"));
        student.addCourse(new Courses("flask"));
        
       
      
         service.saveData(student);
         Student fetchedStudent = service.getStudent(1L);
      // fetchedStudent.getCourses().forEach(c->System.out.println(c.getTitle()));
         System.out.println(fetchedStudent);
    
         
       
    }
}


