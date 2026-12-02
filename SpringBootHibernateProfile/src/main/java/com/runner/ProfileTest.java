package com.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.entity.Flight;
import com.service.FlightService;

@Component
public class ProfileTest implements CommandLineRunner{

	  @Autowired
	  private FlightService service;
	  
	@Override
	public void run(String... args)  {
		
		
		Flight flight = new Flight("AI101", "Air India", "Hyderabad", "Delhi", "10:00 AM", "12:30 PM", 5500, 120);

		try {

			service.saveFlight(flight);

			System.out.println("Flight inserted successfully!");

			System.out.println("Flight ID: " + flight.getFlightId());

		} catch (Exception e) {

			System.out.println("Insert failed: " + e.getMessage());

			return;
		}
		
	}

}
