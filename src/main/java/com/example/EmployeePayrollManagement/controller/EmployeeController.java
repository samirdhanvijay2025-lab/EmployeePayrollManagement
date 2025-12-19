package com.example.EmployeePayrollManagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmployeePayrollManagement.dto.BonusCalculationDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeCreateRequestDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeResponseDTO;
import com.example.EmployeePayrollManagement.dto.SalaryBreakdownDTO;
import com.example.EmployeePayrollManagement.exception.BadRequestException;
import com.example.EmployeePayrollManagement.exception.ResourceNotFoundException;
import com.example.EmployeePayrollManagement.service.EmployeeService;

import jakarta.validation.Valid;

@RestController

public class EmployeeController {
	
	private EmployeeService  employeeService;
	
	public EmployeeController (EmployeeService employeeService) {
		this.employeeService=employeeService;
	}
	
	@PostMapping("/employees")
	public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeCreateRequestDTO e) throws ResourceNotFoundException, BadRequestException{
		EmployeeResponseDTO emp = employeeService.createEmployee(e);
		if(emp==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		
		return new ResponseEntity<EmployeeResponseDTO>(emp, HttpStatus.CREATED);
	}
	
	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeResponseDTO>> getAll() throws BadRequestException{
		List<EmployeeResponseDTO> emp = employeeService.getAllEmployee();
		if(emp == null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
	
		return new ResponseEntity<List<EmployeeResponseDTO>>(emp, HttpStatus.OK);
	}

	@GetMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id) throws ResourceNotFoundException, BadRequestException{
		EmployeeResponseDTO emp = employeeService.getById(id);
		if(emp == null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new ResponseEntity<EmployeeResponseDTO>(emp,HttpStatus.OK);
	}
	
	@PutMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id, @RequestBody EmployeeCreateRequestDTO emp1) throws ResourceNotFoundException, BadRequestException{
		EmployeeResponseDTO emp = employeeService.updateEmployee(id, emp1);
		if(emp == null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new ResponseEntity<EmployeeResponseDTO>(emp, HttpStatus.OK);
	}
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> deleteById(@PathVariable Long id){
		employeeService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/employees/{id}/salary-breakdown")
	public ResponseEntity<SalaryBreakdownDTO> getSalarybreakdown(@Valid @PathVariable Long id) throws ResourceNotFoundException, BadRequestException{
		SalaryBreakdownDTO grossSalary = employeeService.salaryBreakDown(id);
		if(grossSalary==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		
		return new ResponseEntity<SalaryBreakdownDTO>(grossSalary,HttpStatus.OK);
	}
	
	@GetMapping("/employees/{id}/bonus")
	public ResponseEntity<BonusCalculationDTO> getBonus(@PathVariable Long id) throws BadRequestException, ResourceNotFoundException{
		BonusCalculationDTO bonus= employeeService.calculateBonus(id);
		if(bonus==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new  ResponseEntity<BonusCalculationDTO>(bonus,HttpStatus.OK);
	}

}

