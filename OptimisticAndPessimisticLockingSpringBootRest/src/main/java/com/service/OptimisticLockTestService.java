package com.service;

import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.entity.Seat;

@Service
public class OptimisticLockTestService {

	private final SeatBookService service;

	public OptimisticLockTestService(SeatBookService service) {
		this.service = service;
	}

	public void testOptimisticLocking(int seatId) {

		Thread t1 = new Thread(() -> {
			try {
				System.out.println(Thread.currentThread().getName() + " is trying to book the seat with id " + seatId);
				Seat bookSeat = service.bookSeat(seatId);
				System.out
						.println(Thread.currentThread().getName() + " successfully booked the seat with id " + seatId);
			} 
			catch (ObjectOptimisticLockingFailureException e) {
				System.out.println(Thread.currentThread().getName()
						+ " failed due to optimistic lock conflict for seat " + seatId);
			} 
			catch (Exception e) {
				System.out.println(Thread.currentThread().getName() + " failed to book the seat with id " + seatId
						+ " : " + e.getMessage());
			}
		}, "Thread-1");

		
		Thread t2 = new Thread(() -> {
			try {
				System.out.println(Thread.currentThread().getName() + " is trying to book the seat with id " + seatId);
				Seat bookSeat = service.bookSeat(seatId);
				System.out
						.println(Thread.currentThread().getName() + " successfully booked the seat with id " + seatId);
			} 
			catch (ObjectOptimisticLockingFailureException e) {
				System.out.println(Thread.currentThread().getName()
						+ " failed due to optimistic lock conflict for seat " + seatId+" "+ e.getMessage());
			} 
			catch (Exception e) {
				System.out.println(Thread.currentThread().getName() + " failed to book the seat with id " + seatId
						+ " : " + e.getMessage());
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
