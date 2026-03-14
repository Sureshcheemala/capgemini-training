package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.MovieRequestDTO;
import com.example.demo.dto.MovieResponseDTO;
import com.example.demo.service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/movies")
public class MovieController {

	private final MovieService movieService;
	
	@Value("${server.port}")
	private String port;

	public MovieController(MovieService movieService) {
		this.movieService = movieService;
	}
	
	@GetMapping
	public ResponseEntity<List<MovieResponseDTO>> getMovies(){
		return ResponseEntity.ok(movieService.getMovies());
	}
	
	@PostMapping
	public ResponseEntity<MovieResponseDTO> createMovie(@Valid @RequestBody MovieRequestDTO dto){
		return ResponseEntity.ok(movieService.createMovie(dto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<MovieResponseDTO> getById(@PathVariable Long id){
		System.out.println("Movie service instance running on port: " + port);
		return ResponseEntity.ok(movieService.getById(id));
	}
}
