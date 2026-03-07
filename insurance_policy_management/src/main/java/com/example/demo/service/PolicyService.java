package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.PolicyRequestDTO;
import com.example.demo.dto.PolicyResponseDTO;
import com.example.demo.model.PolicyType;

public interface PolicyService {

	PolicyResponseDTO createPolicy(PolicyRequestDTO dto);
	
	List<PolicyResponseDTO> getAllPolicies(String sortBy, String direction, int page, int size);
	
	PolicyResponseDTO getPolicyById(Long id);
	
	PolicyResponseDTO updatePolicy(Long id, PolicyRequestDTO dto);
	
	void cancelPolicy(Long id);
	
	List<PolicyResponseDTO> getPoliciesByType(PolicyType policyType, String sortBy, String direction, int page, int size);
	
	List<PolicyResponseDTO> getPoliciesByPremiumRange(Double minPremiumAmount, Double maxPremiumAmount, String sortBy, String direction, int page, int size);
	
	List<PolicyResponseDTO> getPoliciesByCustomerEmail(String email,  String sortBy, String direction, int page, int size);
}
