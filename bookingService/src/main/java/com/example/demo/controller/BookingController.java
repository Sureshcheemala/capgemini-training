package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BookingRequestDTO;
import com.example.demo.dto.BookingResponseDTO;
import com.example.demo.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bookings")
public class BookingController {
	
	private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}
	
	@GetMapping
	public ResponseEntity<List<BookingResponseDTO>> getBookings(){
		return ResponseEntity.ok(bookingService.getBookings());
	}
	
	@PostMapping
	public ResponseEntity<BookingResponseDTO> bookTickets(@Valid @RequestBody BookingRequestDTO bookingRequestDTO){
		return ResponseEntity.ok(bookingService.bookTicket(bookingRequestDTO));
	}
}
