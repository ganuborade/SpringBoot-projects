package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.SpaceMission;
import com.repository.SpaceMissionRepository;
@Service
public class SpaceMissionService {

	@Autowired
	SpaceMissionRepository repo;
	
	public SpaceMission insertData(SpaceMission sp)
	{
		return repo.save(sp);
	}
	
	public List<SpaceMission> getByAgcyName(String name )
	{
		return repo.findByAgencyName(name);
	}
}
