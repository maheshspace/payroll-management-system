
package com.payroll.employee.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.employee.entity.Employee;
import com.payroll.employee.repository.EmployeeRepository;
import com.payroll.employee.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmployee(Employee employee) {

		// Force MySQL to generate a new employee ID
		//employee.setEmployeeId(null);
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existing = getEmployeeById(id);

		existing.setEmployeeName(employee.getEmployeeName());
		existing.setEmail(employee.getEmail());
		existing.setDepartment(employee.getDepartment());
		existing.setDesignation(employee.getDesignation());
		existing.setBasicSalary(employee.getBasicSalary());

		return employeeRepository.save(existing);
	}

	@Override
	public void deleteEmployee(Long id) {
		Employee employee = getEmployeeById(id);
		employeeRepository.delete(employee);
	}
}
