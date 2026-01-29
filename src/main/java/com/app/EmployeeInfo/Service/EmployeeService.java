
package com.app.EmployeeInfo.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.EmployeeInfo.DTO.EmployeeDTO;
import com.app.EmployeeInfo.Model.Employee;
import com.app.EmployeeInfo.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepo;
	
	
	public void saveEmployee(EmployeeDTO dto) {
		Employee employee = new Employee();
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setContactNo(dto.getContactNo());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());
		employee.setAddedDate(LocalDateTime.now());
		
		employeeRepo.save(employee);
	}
	
	public void updateEmployee(long id, EmployeeDTO dto) {
		Employee employee=employeeRepo.findById(id).get();
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setContactNo(dto.getContactNo());
		employee.setDepartment(dto.getDepartment());
		employee.setSalary(dto.getSalary());
		employeeRepo.save(employee);
	}
}
