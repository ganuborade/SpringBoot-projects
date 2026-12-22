package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.OptimisticLockTestService;
import com.service.PessemisticLockTestService;

@RestController
@RequestMapping("/app")
public class SeatBookingController {

	private OptimisticLockTestService opt;
	private PessemisticLockTestService pesi;

	public SeatBookingController(OptimisticLockTestService opt, PessemisticLockTestService pesi) {

		this.opt = opt;
		this.pesi = pesi;
	}

	@GetMapping("/optimistic/{id}")
	public String optimisticLooking(@PathVariable("id") int seatId) {
		opt.testOptimisticLocking(seatId);
		return "Optimistic lock working successfully";
	}

	@GetMapping("/pesimistic/{id}")
	public String pesimisticLooking(@PathVariable("id") int seatId) {
		pesi.testPesimisticLocking(seatId);
		return "Pesimistic lock working successfully";
	}
}
