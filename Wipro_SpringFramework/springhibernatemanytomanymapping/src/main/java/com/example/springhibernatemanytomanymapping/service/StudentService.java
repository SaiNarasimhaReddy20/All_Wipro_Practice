package com.example.springhibernatemanytomanymapping.service;



import org.springframework.stereotype.Service;

import com.example.springhibernatemanytomanymapping.dao.IStudentDao;
import com.example.springhibernatemanytomanymapping.dao.StudentDaoImpl;
import com.example.springhibernatemanytomanymapping.entity.Student;

@Service
public class StudentService{
	
	private final IStudentDao dao;

	public StudentService(IStudentDao dao) {
		super();
		this.dao = dao;
	}
	
	
	public void saveData(Student student)
	{
		dao.saveStudent(student);
	}
	
	public Student getStudent(Long id)
	{
		
		return dao.getStudent(id);
	}
	
}

