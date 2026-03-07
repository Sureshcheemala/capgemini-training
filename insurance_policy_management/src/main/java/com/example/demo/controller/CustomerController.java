package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CustomerRequstDTO;
import com.example.demo.dto.CustomerResponseDTO;
import com.example.demo.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
	@PostMapping
	public ResponseEntity<CustomerResponseDTO> createCustomer(
			@Valid @RequestBody CustomerRequstDTO dto){
		return ResponseEntity.ok(customerService.createCustomer(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<CustomerResponseDTO>> getCustomers(
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "Asc") String direction,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size){
		return ResponseEntity.ok(customerService.getAllCustomers(sortBy, direction, page, size));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponseDTO> getbyId(@PathVariable Long id){
		return ResponseEntity.ok(customerService.getById(id));
	}
}
