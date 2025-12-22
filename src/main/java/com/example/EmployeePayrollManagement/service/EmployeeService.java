package com.example.EmployeePayrollManagement.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException.InternalServerError;

import com.example.EmployeePayrollManagement.dto.BonusCalculationDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeCreateRequestDTO;
import com.example.EmployeePayrollManagement.dto.EmployeeDtoMapper;
import com.example.EmployeePayrollManagement.dto.EmployeeMapper;
import com.example.EmployeePayrollManagement.dto.EmployeeResponseDTO;
import com.example.EmployeePayrollManagement.dto.SalaryBreakdownDTO;
import com.example.EmployeePayrollManagement.entity.Employee;
import com.example.EmployeePayrollManagement.exception.ResourceNotFoundException;
import com.example.EmployeePayrollManagement.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;

	// modalMapper
	@Autowired
	private ModelMapper modelMapper;

//	mapStruct
	@Autowired
	private EmployeeMapper employeeMapStruct;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public EmployeeResponseDTO createEmployee(EmployeeCreateRequestDTO employeeDto) throws  ResourceNotFoundException {
		employeeDto.validate();
		// if(employee == null) {throw new
		// ResourceNotFoundException("EmployeeCreateRequestDTO is empty");}

		// Employee emp = new Employee();

//		 for model mapper
//		Employee emp = modelMapper.map(employeeDto, Employee.class);
//
		// for Mapper class
		Employee emp = EmployeeDtoMapper.toEntity(employeeDto);

		// for map Struct
//		Employee emp = employeeMapStruct.toEntity(employeeDto);

		// using getter and setter
//		emp.setName(employee.getName());
//		emp.setDepartment(employee.getDepartment());
//		emp.setExperienceYear(employee.getExperienceYear());
//		emp.setBasicSalary(employee.getBasicSalary());
//		

		Employee savedEmployee = employeeRepository.save(emp); 

		// fro mapper class
		EmployeeResponseDTO view = EmployeeDtoMapper.toDto(savedEmployee);

		// for model mapper
//		EmployeeResponseDTO view = modelMapper.map(savedEmployee, EmployeeResponseDTO.class);

		// for mapstruct
//		EmployeeResponseDTO view = employeeMapStruct.toCreateDto(savedEmployee);

		// EmployeeResponseDTO view = new EmployeeResponseDTO();
//		view.setId(savedEmployee.getId());
//		view.setName(savedEmployee.getName());
//		view.setDepartment(savedEmployee.getDepartment());
//		view.setExperienceYear(savedEmployee.getExperienceYear());
//		view.setBasicSalary(savedEmployee.getBasicSalary());

		return view;
	}

	public List<EmployeeResponseDTO> createEmployees(List<EmployeeCreateRequestDTO> employeeDto)
			throws ResourceNotFoundException {

		List<Employee> employee = new ArrayList<>();
		List<Employee> saved = new ArrayList<>();
		List<EmployeeResponseDTO> toview = new ArrayList<>();
		for (EmployeeCreateRequestDTO emp : employeeDto) {
//			Employee e = employeeMapStruct.toEntity(emp);
			Employee e = EmployeeDtoMapper.toEntity(emp);
			e.validate();
			Employee save = new Employee();


			employee.add(e);
			save = employeeRepository.save(e);
			saved.add(save);
			EmployeeResponseDTO response = employeeMapStruct.toCreateDto(save);
			toview.add(response);
		}
		return toview;
	}

	
	public Map<String, EmployeeResponseDTO> createEmployeesMap(Map<String, EmployeeCreateRequestDTO> employeeDto)
			throws ResourceNotFoundException {
		Map<String, EmployeeResponseDTO> responses = new HashMap<>();

		for (Map.Entry<String, EmployeeCreateRequestDTO> entry : employeeDto.entrySet()) {
			String key = entry.getKey(); // to get key 
			EmployeeCreateRequestDTO dto = entry.getValue(); // to store in object of EmployeeCreateRequestDTO

			Employee entity = employeeMapStruct.toEntity(dto);
			entity.validate();

			Employee saved = employeeRepository.save(entity);

			EmployeeResponseDTO resp = employeeMapStruct.toCreateDto(saved);
			
			responses.put(key, resp);
		}
		return responses;
	}

	public List<EmployeeResponseDTO> getAllEmployee() throws ResourceNotFoundException {

		Iterable<Employee> emp = employeeRepository.findAll();

		List<Employee> list = new ArrayList<>();
		emp.forEach(list::add);

//		List<EmployeeResponseDTO> listdto = new ArrayList<>();

		// using mapStruct
		List<EmployeeResponseDTO> listdto = employeeMapStruct.toCreateDtoList(list);

//		for(Employee e : emp) {
//			
////			EmployeeResponseDTO todto = new EmployeeResponseDTO();
////			todto.setId(e.getId());
////			todto.setName(e.getName());
////			todto.setDepartment(e.getDepartment());
////			todto.setExperienceYear(e.getExperienceYear());
////			todto.setBasicSalary(e.getBasicSalary());
////			listdto.add(todto);
//		}

		if (listdto == null) {
			throw new ResourceNotFoundException("No Data Available");
		}
		return listdto;
	}

	public EmployeeResponseDTO getById(Long id) throws ResourceNotFoundException {
		Employee emp = employeeRepository.findById(id).orElse(null);
		if (emp == null)
			throw new ResourceNotFoundException("Id: " + id + "not found/present!");

//		EmployeeResponseDTO toview = new EmployeeResponseDTO(
//				emp.getId(), 
//				emp.getName(), 
//				emp.getDepartment(),
//				emp.getBasicSalary(),
//				emp.getExperienceYear());

		EmployeeResponseDTO toview = employeeMapStruct.toCreateDto(emp);
		return toview;
	}

	public EmployeeResponseDTO updateEmployee(Long id, EmployeeCreateRequestDTO emp) throws ResourceNotFoundException {
		emp.validate();

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Id: " + id + "not found/present!"));

		// if(emp == null) throw new ResourceNotFoundException("Id: " + id + "not
		// found/present!");

//		employee.setName(emp.getName());
//		employee.setDepartment(emp.getDepartment());
//		employee.setBasicSalary(emp.getBasicSalary());
//		employee.setExperienceYear(emp.getExperienceYear());

		// using mapStruct
//		employee = employeeMapStruct.toEntity(emp);

//		EmployeeResponseDTO employees  = new EmployeeResponseDTO(employee.getId(), 
//				employee.getName(), 
//				employee.getDepartment(),
//				employee.getBasicSalary(),
//				employee.getExperienceYear());
//	 	EmployeeResponseDTO employees = employeeMapStruct.toCreateDto(employee);

		employeeMapStruct.updateEntityFromDto(emp, employee);
//		Employee saved  = employeeRepository.save(employee);
		employee.setId(id);

		return employeeMapStruct.toCreateDto(employee);
	}

	public void deleteById(Long id) throws ResourceNotFoundException {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Id: " + id + "not found/present!"));

		employeeRepository.deleteById(id);
	}

	public SalaryBreakdownDTO salaryBreakDown(Long id) throws ResourceNotFoundException {
//		Employee emp = employeeRepository.findById(id).orElse(null);
//		if (emp == null)
//			throw new ResourceNotFoundException("Id: " + id + "not found/present!");

		Employee emp = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Id: " + id + "not found/present!"));
//	

		double salary = emp.getBasicSalary();

		double hra = 0.2 * salary;
		double pf = 0.12 * salary;

		double totalSalary = salary + hra - pf;

		SalaryBreakdownDTO s = new SalaryBreakdownDTO();
		s.setBasicSalary(emp.getBasicSalary());
		s.setId(emp.getId());
		s.setHra(hra);
		s.setPf(pf);
		s.setGrossSalary(totalSalary);

		return s;
	}

	public BonusCalculationDTO calculateBonus(Long id) throws ResourceNotFoundException {
//		Employee emp = employeeRepository.findById(id).orElse(null);
//		if (emp == null)
//			throw new ResourceNotFoundException("Id: " + id + "not found/present!");
		Employee emp = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No such id"));

		int exp = emp.getExperienceYear();
		double bonus = 0;
		if (exp >= 5) {
			bonus = 0.15 * emp.getBasicSalary();
		} else {
			bonus = 0.05 * emp.getBasicSalary();
		}
		double Total = bonus + emp.getBasicSalary();

		BonusCalculationDTO bonus1 = new BonusCalculationDTO();
		bonus1.setBonus(bonus);
		bonus1.setExperienceYear(emp.getExperienceYear());
		bonus1.setGrossSalary(Total);
		bonus1.setId(emp.getId());

		return bonus1;
	}

}
