package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CustomerRequstDTO;
import com.example.demo.dto.CustomerResponseDTO;

public interface CustomerService {
	
	CustomerResponseDTO createCustomer(CustomerRequstDTO customerRequstDTO);
	
	List<CustomerResponseDTO> getAllCustomers(String sortBy, String direction, int page, int size);
	
	CustomerResponseDTO getById(Long id);
}
