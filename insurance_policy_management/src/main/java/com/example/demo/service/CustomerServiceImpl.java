package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerMapper;
import com.example.demo.dto.CustomerRequstDTO;
import com.example.demo.dto.CustomerResponseDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{

	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private CustomerMapper customerMapper;
	
	@Override
	public CustomerResponseDTO createCustomer(CustomerRequstDTO customerRequstDTO) {
		Customer customer = customerMapper.toEntity(customerRequstDTO);
		return customerMapper.toDTO(customerRepository.save(customer));
	}

	private Pageable buildPageable(int page, int size, String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
		return PageRequest.of(page, size, sort);
	}
	
	@Override
	public List<CustomerResponseDTO> getAllCustomers(String sortBy, String direction, int page, int size) {
		Pageable pageable = buildPageable(page, size, sortBy, direction);
		return customerRepository.findAll(pageable)
				.stream().map(customerMapper::toDTO).toList();
	}

	@Override
	public CustomerResponseDTO getById(Long id) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"));
		return customerMapper.toDTO(customer);
	}

}
