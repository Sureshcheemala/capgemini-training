package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.model.PolicyType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyRequestDTO {
	
	@NotNull(message = "Policy Should not be Blank")
	private Long policyNumber;
	
	@NotNull
	private PolicyType policyType;
	
	@NotNull(message = "Policy Should not be Blank")
	private Double premiumAmount;
	
	@NotNull(message = "Policy Should not be Blank")
	private Double coverageAmount;
	
	@NotNull(message = "Start Date is Required")
	@PastOrPresent
	private LocalDate startDate;
	
	@NotNull(message = "End Date is Required")
	@FutureOrPresent
	private LocalDate endDate;
	
	@NotNull(message = "Customer Should not be Blank")
	private Long customerId;
}
