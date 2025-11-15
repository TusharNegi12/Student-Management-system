package com.tushar.StudentManagementSystem.service;

import java.util.List;

import com.tushar.StudentManagementSystem.entity.Student;

public interface StudentService {
	
	public List <Student> getAllStudents();
	
	public Student saveStudent(Student student);
	
public Student getById(int id);
public void deleteById(int id);


}
