package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Astronaut;
import com.repository.AstronautRepository;

@Service
public class AstronautService {

	@Autowired
	AstronautRepository repo;

	public Astronaut saveData(Astronaut astronaut) {
		astronaut.setCurrentlyActive(true);
		return repo.save(astronaut);
	}

	public List<Astronaut> getAll() {
		return repo.findAll();
	}

	public Astronaut getByid(long id) {
		return repo.findById(id).orElse(null);
		
	}
	
	public List<Astronaut> getByName(String name) {
		return repo.findByAstronautName(name);
	}
	
	public List<Astronaut> geByMissionCount(int count) {
		return repo.findByMissionCountGreaterThan(count);
	}

}
