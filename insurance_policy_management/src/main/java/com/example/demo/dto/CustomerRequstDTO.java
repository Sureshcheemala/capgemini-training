package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequstDTO {
	
	@NotBlank(message = "Name should not be empty")
	private String name;
	
	@Email(message = "Incorrect email")
	private String email;
	
	@NotNull(message = "Phone Number should not be empty")
	private Long phoneNumber;
	
	@NotNull(message = "Address should not be empty")
	private String address;
}
