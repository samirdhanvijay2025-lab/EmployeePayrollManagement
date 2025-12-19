package com.example.EmployeePayrollManagement.dto;

import com.example.EmployeePayrollManagement.entity.Employee;

import jakarta.validation.Valid;


public class EmployeeDtoMapper {
	
	public static Employee toEntity(@Valid EmployeeCreateRequestDTO employeedto) {
		if(employeedto == null) return null;

		Employee emp = new Employee();
		emp.setName(employeedto.getName());
		emp.setDepartment(employeedto.getDepartment());
		emp.setExperienceYear(employeedto.getExperienceYear());
		emp.setBasicSalary(employeedto.getBasicSalary());
		return emp;	
	}

	public static EmployeeResponseDTO toDto(Employee employee) {
		if(employee == null) return null;
		EmployeeResponseDTO view = new EmployeeResponseDTO();
		view.setId(employee.getId());
		view.setName(employee.getName());
		view.setDepartment(employee.getDepartment());
		view.setExperienceYear(employee.getExperienceYear());
		view.setBasicSalary(employee.getBasicSalary());
		return view; 
	}
}
