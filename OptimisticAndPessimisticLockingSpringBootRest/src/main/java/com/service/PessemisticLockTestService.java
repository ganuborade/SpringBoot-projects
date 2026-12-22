package com.service;

import org.springframework.stereotype.Service;
import com.entity.Seat;

@Service
public class PessemisticLockTestService {

	private final SeatBookService service;

	public PessemisticLockTestService(SeatBookService service) {
		this.service = service;
	}

	public void testPesimisticLocking(int seatId) {

		Thread t1 = new Thread(() -> {
			try {
				System.out.println(Thread.currentThread().getName() + " is trying to book the seat with id " + seatId);
				Seat bookSeat = service.bookSeatPesi(seatId);
				System.out.println(Thread.currentThread().getName() + " successfully booked the seat with id " + seatId);
			} 
			catch (Exception e) {
				System.out.println(Thread.currentThread().getName() + " failed to book the seat with id " + seatId + " : " + e.getMessage());
			}
		}, "Thread-1");

		Thread t2 = new Thread(() -> {
			try {
				System.out.println(Thread.currentThread().getName() + " is trying to book the seat with id " + seatId);
				// Both threads must call bookSeatPesi to test pessimistic locking!
				Seat bookSeat = service.bookSeatPesi(seatId);
				System.out.println(Thread.currentThread().getName() + " successfully booked the seat with id " + seatId);
			}
			catch (Exception e) {
				System.out.println(Thread.currentThread().getName() + " failed to book the seat with id " + seatId + " : " + e.getMessage());
			}
		}, "Thread-2");

		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} 
		catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
