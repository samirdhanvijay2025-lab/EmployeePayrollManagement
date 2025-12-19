package com.example.EmployeePayrollManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter@AllArgsConstructor
@NoArgsConstructor
public class SalaryBreakdownDTO {

	Long id;
	
	Double basicSalary;
	
	Double hra;
	
	Double pf;
	
	Double grossSalary ;
	
}
