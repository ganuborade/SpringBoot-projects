package com.service;

import org.springframework.stereotype.Service;

import com.entity.Seat;
import com.repository.SeatBookRepository;

import jakarta.transaction.Transactional;

@Service
public class SeatBookService {

	private final SeatBookRepository repo;

	public SeatBookService(SeatBookRepository repo) {
		this.repo = repo;
	}

	@Transactional
	public Seat bookSeat(int id) { // Optimistic Locking
		Seat seat = repo.findById(id).orElseThrow(() -> new RuntimeException("Seat not found with id " + id));

		if (seat.isBooked()) {
			throw new RuntimeException("Seat is already booked with id: " + seat.getId());
		}

		seat.setBooked(true);
		return repo.save(seat);
	}

	@Transactional
	public Seat bookSeatPesi(int id) { // Pessimistic Locking
		Seat seat = repo.findByIdAndLock(id);

		if (seat == null) {
			throw new RuntimeException("Seat not found with id " + id);
		}

		if (seat.isBooked()) {
			throw new RuntimeException("Seat is already booked with id: " + seat.getId());
		}

		seat.setBooked(true);
		return repo.save(seat);
	}
}
