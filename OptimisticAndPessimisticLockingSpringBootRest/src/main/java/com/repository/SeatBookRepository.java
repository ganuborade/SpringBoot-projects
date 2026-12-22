package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entity.Seat;

import jakarta.persistence.LockModeType;
@Repository
public interface SeatBookRepository extends JpaRepository<Seat, Integer> {

	 @Lock(LockModeType.PESSIMISTIC_WRITE)
	 @Query("SELECT s FROM Seat s WHERE s.id = :id")
	 public Seat findByIdAndLock(@Param("id") int id);


	

	
}
