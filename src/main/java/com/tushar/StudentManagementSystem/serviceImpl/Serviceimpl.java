package com.tushar.StudentManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tushar.StudentManagementSystem.entity.Student;
import com.tushar.StudentManagementSystem.service.StudentService;
@Service
public class Serviceimpl implements StudentService {
@Autowired
	 com.tushar.StudentManagementSystem.repository.Studentrepository  Studentrepository;
	@Override
	public List<Student> getAllStudents() {
	
		List<Student> list= Studentrepository.findAll();
		return list;
	}
   @Override
   public Student saveStudent(Student student) {
	   
	   return Studentrepository.save(student);
   }
@Override
public Student getById(int id) {
	
	return Studentrepository.findById(id).get();
}
@Override
public void deleteById(int id) {
	Studentrepository.deleteById(id);
	
}

	
}

