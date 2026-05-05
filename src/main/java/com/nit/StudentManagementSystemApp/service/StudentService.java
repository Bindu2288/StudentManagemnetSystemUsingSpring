package com.nit.StudentManagementSystemApp.service;

import java.util.List;

import com.nit.StudentManagementSystemApp.entity.Student;

public interface StudentService {
	
	public List<Student> getAllStudent() ;
	
	public Student getStudentById(int id);
	
	public void saveStudent(Student s);
	
	public Student updateStudent( Student s);
	
	public void deleteStudent(int id);
	
	

}
