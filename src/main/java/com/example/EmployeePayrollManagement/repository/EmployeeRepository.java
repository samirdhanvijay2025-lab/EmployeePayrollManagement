package com.example.EmployeePayrollManagement.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeePayrollManagement.entity.Employee;
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {

}
