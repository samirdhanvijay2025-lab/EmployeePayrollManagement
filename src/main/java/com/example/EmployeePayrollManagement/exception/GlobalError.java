package com.example.EmployeePayrollManagement.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GlobalError {

		private LocalDateTime localDateTime;
		private String message;
		private String path;
		private String errorCode;
		
}
