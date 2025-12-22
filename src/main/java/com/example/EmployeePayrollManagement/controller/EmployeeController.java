package com.example.EmployeePayrollManagement.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpServerErrorException.InternalServerError;

import com.example.EmployeePayrollManagement.dto.BonusCalculationDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeCreateRequestDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeResponseDTO;
import com.example.EmployeePayrollManagement.dto.SalaryBreakdownDTO;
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
	public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeCreateRequestDTO e) throws InternalServerError,ResourceNotFoundException, BadRequestException{
		EmployeeResponseDTO emp = employeeService.createEmployee(e);
		if(emp==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		
		return new ResponseEntity<EmployeeResponseDTO>(emp, HttpStatus.CREATED);
	}
	
	
	@PostMapping("/employees/list")
	public ResponseEntity<List<EmployeeResponseDTO>> createEmployees(@Valid @RequestBody List<EmployeeCreateRequestDTO> e) throws ResourceNotFoundException, BadRequestException{
		List<EmployeeResponseDTO> emp = employeeService.createEmployees(e);
		if(emp==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		
		return new ResponseEntity<List<EmployeeResponseDTO>>(emp, HttpStatus.CREATED);
	}
	

	
	@PostMapping("/employees/map")
	public ResponseEntity<Map<String,EmployeeResponseDTO>> createEmployeesMap( @RequestBody Map<String,@Valid EmployeeCreateRequestDTO> e) throws ResourceNotFoundException, BadRequestException{
		Map<String, EmployeeResponseDTO> emp = employeeService.createEmployeesMap(e);
		if(emp==null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new ResponseEntity<Map<String, EmployeeResponseDTO>>(emp, HttpStatus.CREATED);
	}
	
	
	
	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeResponseDTO>> getAll() throws  ResourceNotFoundException{
		List<EmployeeResponseDTO> emp = employeeService.getAllEmployee();
	
		return new ResponseEntity<List<EmployeeResponseDTO>>(emp, HttpStatus.OK);
	}

	@GetMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> getById(@Valid @PathVariable Long id) throws   ResourceNotFoundException, BadRequestException{
		
		if(id == null || id <0) {
			throw new BadRequestException("Id is empty");
		}
		EmployeeResponseDTO emp = employeeService.getById(id);
		if(emp == null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new ResponseEntity<EmployeeResponseDTO>(emp,HttpStatus.OK);
	}
	
	@PutMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id, @RequestBody EmployeeCreateRequestDTO emp1) throws ResourceNotFoundException, BadRequestException{
		EmployeeResponseDTO emp = employeeService.updateEmployee(id, emp1);
		if(id == null || id <0) {
			throw new BadRequestException("Id is empty");
		}
		if(emp == null) {
			throw new BadRequestException("EmployeeResponseDTO is empty");
		}
		return new ResponseEntity<EmployeeResponseDTO>(emp, HttpStatus.OK);
	}
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<EmployeeResponseDTO> deleteById(@PathVariable Long id) throws ResourceNotFoundException{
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

