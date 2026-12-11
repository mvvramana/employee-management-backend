package com.ems.app.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequestDto {

	@NotBlank(message = "Employee code is required")
	private String employeeCode;

	@NotBlank(message = "First name is required")
	private String firstName;

	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	private String phone;

	@NotNull(message = "Joining date is required")
	private LocalDate joiningDate;

	@NotNull(message = "Department ID is required")
	private Long departmentId;

	@NotNull(message = "Designation ID is required")
	private Long designationId;

	private Long managerId;
}
