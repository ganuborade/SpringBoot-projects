package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Doctor;
import com.repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DoctorRepository repo;
	
	public Doctor insertData(Doctor d)
	{
		return repo.save(d);
	}
}
