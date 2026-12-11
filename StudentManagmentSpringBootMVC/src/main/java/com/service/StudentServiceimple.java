package com.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.entity.StudentData;
import com.repository.Studentrepo;

@Service
public class StudentServiceimple implements StudentService {

	private Studentrepo repository;

	public StudentServiceimple(Studentrepo repository) {

		this.repository = repository;
	}

	public StudentData insertStudent(StudentData student) {
		return repository.save(student);
	}

	public List<StudentData> getAllStudents() {
		return repository.findAll();
	}

	public Optional<StudentData> findById(long id) {
		return repository.findById(id);
	}

	public StudentData updateStudent(StudentData student) {
		return repository.save(student);
	}

	public void deleteStudent(long id) {
		repository.deleteById(id);
	}

	public List<StudentData> findByName(String name) {

		return repository.findByNameIgnoreCase(name);
	}

	public List<StudentData> findByCourseContaining(String course) {
		if (course == null || course.isBlank()) {
			return Collections.emptyList(); // or repository.findAll();
		}
		return repository.findByCourseContainsIgnoreCase(course.trim());
	}

}
