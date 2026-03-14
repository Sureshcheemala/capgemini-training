package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookingId;
	
	private Long movieId;
	
	private Integer tickets;
	
	private Double totalAmount;

	public Booking(Long movieId, Integer tickets, Double totalAmount) {
		super();
		this.movieId = movieId;
		this.tickets = tickets;
		this.totalAmount = totalAmount;
	}
	
	
}
