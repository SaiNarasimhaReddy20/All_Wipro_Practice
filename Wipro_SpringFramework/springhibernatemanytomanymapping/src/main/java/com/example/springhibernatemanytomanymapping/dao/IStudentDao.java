package com.example.springhibernatemanytomanymapping.dao;

import com.example.springhibernatemanytomanymapping.entity.Student;

public interface IStudentDao
{
	public void saveStudent(Student student);
	public Student getStudent(Long id) ;
}

