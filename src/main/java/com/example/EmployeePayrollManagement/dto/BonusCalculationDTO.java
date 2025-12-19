package com.example.EmployeePayrollManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter@AllArgsConstructor
@NoArgsConstructor
public class BonusCalculationDTO {

	Long id;
	
	Integer experienceYear;
	
	Double bonus ;
	
	Double grossSalary;

	
}


