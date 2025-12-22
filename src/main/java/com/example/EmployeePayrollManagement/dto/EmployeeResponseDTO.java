package com.example.EmployeePayrollManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter@AllArgsConstructor
@NoArgsConstructor

public class EmployeeResponseDTO {


	Long id;
	

	String name;


	String department;

	double basicSalary;

	Integer experienceYear;
	
//	//for map
//	private String externalCode;
}
