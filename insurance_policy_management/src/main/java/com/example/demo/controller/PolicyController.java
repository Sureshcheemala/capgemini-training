package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PolicyRequestDTO;
import com.example.demo.dto.PolicyResponseDTO;
import com.example.demo.model.PolicyType;
import com.example.demo.service.PolicyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

	@Autowired
	private PolicyService policyService;
	
	@PostMapping
	public ResponseEntity<PolicyResponseDTO> createPolicy(@Valid @RequestBody PolicyRequestDTO dto){
		return ResponseEntity.ok(policyService.createPolicy(dto));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PolicyResponseDTO> updatePolicy(
			@PathVariable Long id, @Valid @RequestBody PolicyRequestDTO dto){
		return ResponseEntity.ok(policyService.updatePolicy(id, dto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> cancelPolicy(@PathVariable Long id){
		policyService.cancelPolicy(id);
		return ResponseEntity.ok("Policy Successfully Cancelled!");
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PolicyResponseDTO> getPolicyById(@PathVariable Long id){
		return ResponseEntity.ok(policyService.getPolicyById(id));
	}
	
	@GetMapping
	public ResponseEntity<List<PolicyResponseDTO>> getPolicy(
			@RequestParam(required = false) PolicyType policyType,
			@RequestParam(required = false) Double minPremium,
			@RequestParam(required = false) Double maxPremium,
			@RequestParam(required = false) String email,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "Asc") String direction
			){
		if(policyType != null) {
			return ResponseEntity.ok(policyService.getPoliciesByType(policyType, sortBy, direction, page, size));
		}
		if(minPremium != null && maxPremium !=null) {
			return ResponseEntity.ok(policyService.getPoliciesByPremiumRange(minPremium, maxPremium, sortBy, direction, page, size));
		}
		if(email != null) {
			return ResponseEntity.ok(policyService.getPoliciesByCustomerEmail(email, sortBy, direction, page, size));
		}
		return ResponseEntity.ok(policyService.getAllPolicies(sortBy, direction, page, size));
	}
}
