package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BookingMapper;
import com.example.demo.dto.BookingRequestDTO;
import com.example.demo.dto.BookingResponseDTO;
import com.example.demo.dto.MovieResponseDTO;
import com.example.demo.feign.MovieClient;
import com.example.demo.model.Booking;
import com.example.demo.repository.BookingRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class BookingServiceImpl implements BookingService{

	private final BookingRepository bookingRepository;
	
	private final BookingMapper bookingMapper;
	
	private final MovieClient movieClient;

	public BookingServiceImpl(BookingRepository bookingRepository, BookingMapper bookingMapper, MovieClient movieClient) {
		super();
		this.bookingRepository = bookingRepository;
		this.bookingMapper = bookingMapper;
		this.movieClient = movieClient;
	}

	@CircuitBreaker(name = "movieService", fallbackMethod = "movieFallback")
	@Override
	public BookingResponseDTO bookTicket(BookingRequestDTO requestDTO) {
		Booking booking = bookingMapper.toEntity(requestDTO);
		MovieResponseDTO movieResponseDTO = movieClient.getMovie(requestDTO.getMovieId());
		Double total = movieResponseDTO.getPrice() * requestDTO.getTickets();
		booking.setTotalAmount(total);
		bookingRepository.save(booking);
		return bookingMapper.toDTO(booking);
	}
	
	public Booking movieFallback(Booking booking, Throwable t) {
		System.out.println("Movie service is down. Returning dummy Booking" + t.getMessage());
		
		Booking dummyBooking = new Booking();
		dummyBooking.setMovieId(booking.getMovieId());
		dummyBooking.setTickets(booking.getTickets());
		dummyBooking.setTotalAmount(0.0);
		return dummyBooking;
	}

	@Override
	public List<BookingResponseDTO> getBookings() {
		return bookingRepository.findAll().stream().map(bookingMapper::toDTO).toList();
	}
	
	
}
