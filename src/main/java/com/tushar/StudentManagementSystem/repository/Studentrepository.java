package com.tushar.StudentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.StudentManagementSystem.entity.Student;

@Repository
public interface Studentrepository extends JpaRepository<Student,Integer>{

}
