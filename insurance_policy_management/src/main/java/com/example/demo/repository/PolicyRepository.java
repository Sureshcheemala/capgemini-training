package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Policy;
import com.example.demo.model.PolicyType;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long>{
	
	List<Policy> findByPolicyType(PolicyType policyType, Pageable pageable);
	
	List<Policy> findByCustomer_Id(Long id, Pageable pageable);
	
	List<Policy> findByPremiumAmountBetween(Double minPremiumAmount, Double maxPremiumAmount, Pageable pageable);
	
	List<Policy> findPoliciesByCustomerEmail(String email, Pageable pageable);
}
