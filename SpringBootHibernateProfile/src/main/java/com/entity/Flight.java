package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "flight_data")
@Data
public class Flight {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flight_id")
	private int flightId;

	@Column(name = "flight_number")
	private String flightNumber;

	@Column(name = "airline_name")
	private String airlineName;

	@Column(name = "source")
	private String source;

	@Column(name = "destination")
	private String destination;

	@Column(name = "departure_time")
	private String departureTime;

	@Column(name = "arrival_time")
	private String arrivalTime;

	@Column(name = "ticket_price")
	private double ticketPrice;

	@Column(name = "available_seats")
	private int availableSeats;

	public Flight(String flightNumber, String airlineName, String source, String destination, String departureTime,
			String arrivalTime, double ticketPrice, int availableSeats) {

		this.flightNumber = flightNumber;
		this.airlineName = airlineName;
		this.source = source;
		this.destination = destination;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.ticketPrice = ticketPrice;
		this.availableSeats = availableSeats;
	}

}
