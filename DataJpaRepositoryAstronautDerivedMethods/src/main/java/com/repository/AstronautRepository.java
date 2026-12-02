package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Astronaut;

@Repository
public interface AstronautRepository extends JpaRepository<Astronaut, Long> 
{
	public List<Astronaut> findByAstronautName(String name);
	
	public List<Astronaut> findByMissionCountGreaterThan(int count);
}
