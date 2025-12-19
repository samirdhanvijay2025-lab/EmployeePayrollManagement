package com.example.EmployeePayrollManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Employees")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	

	@NotBlank
	@NotNull
	String name;

	@NotBlank
	@NotNull
	String department;

	@Min(value = 0, message = "basicSalary must be greater than 0")
	double basicSalary;

	@Min(value = 0, message = "experienceYear must be more than 0")
	Integer experienceYear;

	
	public void validate() {
        // name must not be null/blank
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be null or blank.");
        }

        // department must not be null/blank
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee department must not be null or blank.");
        }

        // basicSalary must be greater than 0
        if (basicSalary <= 0) {
            throw new IllegalArgumentException("Employee basicSalary must be greater than 0.");
        }

        // experienceYears must be 0 or more
        if (experienceYear < 0) {
            throw new IllegalArgumentException("Employee experienceYears must be 0 or more.");
        }

}
}
