package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.SpaceMission;
@Repository
public interface SpaceMissionRepository extends JpaRepository<SpaceMission,Long>{

	public List<SpaceMission> findByAgencyName(String name);
	
}
