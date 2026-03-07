package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PolicyMapper;
import com.example.demo.dto.PolicyRequestDTO;
import com.example.demo.dto.PolicyResponseDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Customer;
import com.example.demo.model.Policy;
import com.example.demo.model.PolicyType;
import com.example.demo.model.Status;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.PolicyRepository;

@Service
public class PolicyServiceImpl implements PolicyService{
	
	@Autowired
	private PolicyRepository policyRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private PolicyMapper mapper;

	@Override
	public PolicyResponseDTO createPolicy(PolicyRequestDTO dto) {
		Policy policy = mapper.toEntity(dto);
		Customer customer = customerRepository.findById(dto.getCustomerId())
				.orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"));
		policy.setCustomer(customer);
		policy.setStatus(Status.ACTIVE);
		return mapper.toDTO(policyRepository.save(policy));
	}

	@Override
	public PolicyResponseDTO updatePolicy(Long id, PolicyRequestDTO dto) {
		Policy existingPolicy = policyRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));
		existingPolicy.setPolicyNumber(dto.getPolicyNumber());
		existingPolicy.setPremiumAmount(dto.getPremiumAmount());
		existingPolicy.setCoverageAmount(dto.getCoverageAmount());
		existingPolicy.setStartDate(dto.getStartDate());
		existingPolicy.setEndDate(dto.getEndDate());
		Customer customer = customerRepository.findById(dto.getCustomerId())
				.orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));
		existingPolicy.setCustomer(customer);
		return mapper.toDTO(policyRepository.save(existingPolicy));
	}
	
	@Override
	public void cancelPolicy(Long id) {
		Policy policy = policyRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));
		policyRepository.delete(policy);
		
	}
	
	private Pageable buildPageable(int page, int size, String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
		return PageRequest.of(page, size, sort);
	}
	
	@Override
	public List<PolicyResponseDTO> getAllPolicies(String sortBy, String direction, int page, int size) {
		Pageable pageable = buildPageable(page, size, sortBy, direction);
		return policyRepository.findAll(pageable).stream().map(mapper::toDTO).toList();
	}
	
	@Override
	public PolicyResponseDTO getPolicyById(Long id) {
		Policy policy = policyRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));
		return mapper.toDTO(policy);
	}
	
	@Override
	public List<PolicyResponseDTO> getPoliciesByType(
			PolicyType policyType, String sortBy, String direction, int page, int size) {
		Pageable pageable = buildPageable(page, size, sortBy, direction);
		return policyRepository.findByPolicyType(policyType, pageable)
				.stream().map(mapper::toDTO).toList();
	}

	@Override
	public List<PolicyResponseDTO> getPoliciesByPremiumRange(
			Double minPremiumAmount, Double maxPremiumAmount,  String sortBy, String direction, int page, int size) {
		Pageable pageable = buildPageable(page, size, sortBy, direction);
		return policyRepository.findByPremiumAmountBetween(minPremiumAmount, maxPremiumAmount, pageable)
				.stream().map(mapper::toDTO).toList();
	}

	@Override
	public List<PolicyResponseDTO> getPoliciesByCustomerEmail(
			String email, String sortBy, String direction, int page, int size) {
		Pageable pageable = buildPageable(page, size, sortBy, direction);
		return policyRepository.findPoliciesByCustomerEmail(email, pageable)
				.stream().map(mapper::toDTO).toList();
	}

}
