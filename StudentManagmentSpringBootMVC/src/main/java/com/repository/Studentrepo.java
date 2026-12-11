package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.StudentData;

@Repository
public interface Studentrepo extends JpaRepository<StudentData, Long> {

	public List<StudentData> findByNameIgnoreCase(String name);
	
	public List<StudentData> findByCourseContainsIgnoreCase(String name);
}
