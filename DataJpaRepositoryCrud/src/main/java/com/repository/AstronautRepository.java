package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Astronaut;

@Repository
public interface AstronautRepository extends JpaRepository<Astronaut, Long> 
{
	
}
