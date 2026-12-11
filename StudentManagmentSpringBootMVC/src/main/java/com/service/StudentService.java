package com.service;

import java.util.List;
import java.util.Optional;

import com.entity.StudentData;

public interface StudentService {

	public StudentData insertStudent(StudentData student);

	public List<StudentData> getAllStudents() ;

	public Optional<StudentData> findById(long id);
	
	public List<StudentData> findByName(String name);
	
	public StudentData updateStudent(StudentData student);
	
	public void deleteStudent(long id);
}
