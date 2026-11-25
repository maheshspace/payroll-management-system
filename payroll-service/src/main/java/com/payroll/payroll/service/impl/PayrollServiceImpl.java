
package com.payroll.payroll.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.payroll.entity.Payroll;
import com.payroll.payroll.repository.PayrollRepository;
import com.payroll.payroll.service.PayrollService;

import com.payroll.payroll.client.EmployeeClient;
import com.payroll.payroll.dto.EmployeeResponse;

import com.payroll.payroll.client.AttendanceClient;

@Service
public class PayrollServiceImpl implements PayrollService {

	private final PayrollRepository payrollRepository;

	//
	private final EmployeeClient employeeClient;

	//
	private final AttendanceClient attendanceClient;

	// Constructor Injection
	public PayrollServiceImpl(PayrollRepository payrollRepository, EmployeeClient employeeClient,
			AttendanceClient attendanceClient) {

		this.payrollRepository = payrollRepository;
		this.employeeClient = employeeClient;
		this.attendanceClient = attendanceClient;
	}

	// Generate Payroll
	/*
	 * @Override
	 * 
	 * public Payroll generatePayroll(Payroll payroll) {
	 * 
	 * // Step 1: Validate employee ID if (payroll.getEmployeeId() == null ||
	 * payroll.getEmployeeId() <= 0) { throw new
	 * IllegalArgumentException("Invalid employee ID"); }
	 * 
	 * // Step 2: Call Employee Service using OpenFeign EmployeeResponse employee =
	 * employeeClient.getEmployeeById(payroll.getEmployeeId());
	 * 
	 * // Step 3: Get actual salary from Employee Service if
	 * (employee.getBasicSalary() == null) { throw new IllegalStateException(
	 * "Employee salary is not available"); }
	 * 
	 * payroll.setBasicSalary(employee.getBasicSalary());
	 * 
	 * // Step 4: Validate payroll details validatePayroll(payroll);
	 * 
	 * // Step 5: Check duplicate payroll checkDuplicatePayroll(
	 * payroll.getEmployeeId(), payroll.getMonth(), payroll.getYear(), null );
	 * 
	 * // Step 6: Calculate net salary BigDecimal netSalary =
	 * payroll.getBasicSalary() .subtract(payroll.getDeductions());
	 * 
	 * payroll.setNetSalary(netSalary);
	 * 
	 * // Step 7: Save payroll return payrollRepository.save(payroll); }
	 */

	@Override
	public Payroll generatePayroll(Payroll payroll) {

		// Step 1: Validate employee ID
		if (payroll.getEmployeeId() == null || payroll.getEmployeeId() <= 0) {
			throw new IllegalArgumentException("Invalid employee ID");
		}

		// Step 2: Fetch employee details
		EmployeeResponse employee = employeeClient.getEmployeeById(payroll.getEmployeeId());

		if (employee.getBasicSalary() == null) {
			throw new IllegalStateException("Employee salary is not available");
		}

		// Step 3: Get actual basic salary
		payroll.setBasicSalary(employee.getBasicSalary());

		// Step 4: Validate month and year
		if (payroll.getMonth() == null || payroll.getMonth() < 1 || payroll.getMonth() > 12) {
			throw new IllegalArgumentException("Month must be between 1 and 12");
		}

		if (payroll.getYear() == null || payroll.getYear() <= 0) {
			throw new IllegalArgumentException("Invalid payroll year");
		}

		// Step 5: Fetch present days from Attendance Service
		Long presentDays = attendanceClient.getPresentDays(payroll.getEmployeeId(), payroll.getMonth(),
				payroll.getYear());

		// Step 6: Set attendance count
		payroll.setPresentDays(Math.toIntExact(presentDays));

		// Step 7: Validate remaining payroll details
		validatePayroll(payroll);

		// Step 8: Check duplicate payroll
		checkDuplicatePayroll(payroll.getEmployeeId(), payroll.getMonth(), payroll.getYear(), null);

		// Step 9: Calculate net salary
		BigDecimal netSalary = payroll.getBasicSalary().subtract(payroll.getDeductions());

		payroll.setNetSalary(netSalary);

		// Step 10: Save payroll
		return payrollRepository.save(payroll);
	}

	/*
	 * public Payroll generatePayroll(Payroll payroll) {
	 * 
	 * validatePayroll(payroll);
	 * 
	 * checkDuplicatePayroll( payroll.getEmployeeId(), payroll.getMonth(),
	 * payroll.getYear(), null );
	 * 
	 * BigDecimal netSalary = payroll.getBasicSalary()
	 * .subtract(payroll.getDeductions());
	 * 
	 * payroll.setNetSalary(netSalary);
	 * 
	 * return payrollRepository.save(payroll); }
	 */
	// Get All Payroll Records
	@Override
	public List<Payroll> getAllPayrolls() {

		return payrollRepository.findAll();
	}

	// Get Payroll By ID
	@Override
	public Payroll getPayrollById(Long payrollId) {

		return payrollRepository.findById(payrollId)
				.orElseThrow(() -> new RuntimeException("Payroll not found with ID: " + payrollId));
	}

	// Get Payroll By Employee ID
	@Override
	public List<Payroll> getPayrollByEmployeeId(Long employeeId) {

		return payrollRepository.findByEmployeeId(employeeId);
	}

	// Get Payroll By Month and Year
	@Override
	public List<Payroll> getPayrollByMonthAndYear(Integer month, Integer year) {

		return payrollRepository.findByMonthAndYear(month, year);
	}

	// Update Payroll
	@Override
	public Payroll updatePayroll(Long payrollId, Payroll payroll) {

		Payroll existingPayroll = getPayrollById(payrollId);

		validatePayroll(payroll);

		checkDuplicatePayroll(payroll.getEmployeeId(), payroll.getMonth(), payroll.getYear(), payrollId);

		existingPayroll.setEmployeeId(payroll.getEmployeeId());
		existingPayroll.setMonth(payroll.getMonth());
		existingPayroll.setYear(payroll.getYear());
		existingPayroll.setBasicSalary(payroll.getBasicSalary());
		existingPayroll.setPresentDays(payroll.getPresentDays());
		existingPayroll.setDeductions(payroll.getDeductions());

		BigDecimal netSalary = payroll.getBasicSalary().subtract(payroll.getDeductions());

		existingPayroll.setNetSalary(netSalary);

		return payrollRepository.save(existingPayroll);
	}

	// Delete Payroll
	@Override
	public void deletePayroll(Long payrollId) {

		Payroll payroll = getPayrollById(payrollId);

		payrollRepository.delete(payroll);
	}

	// Validate Payroll Data
	private void validatePayroll(Payroll payroll) {

		if (payroll.getEmployeeId() == null || payroll.getEmployeeId() <= 0) {
			throw new IllegalArgumentException("Invalid employee ID");
		}

		if (payroll.getMonth() == null || payroll.getMonth() < 1 || payroll.getMonth() > 12) {
			throw new IllegalArgumentException("Month must be between 1 and 12");
		}

		if (payroll.getYear() == null || payroll.getYear() <= 0) {
			throw new IllegalArgumentException("Invalid payroll year");
		}

		if (payroll.getBasicSalary() == null || payroll.getBasicSalary().compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Invalid basic salary");
		}

		if (payroll.getDeductions() == null || payroll.getDeductions().compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Invalid deductions");
		}

		if (payroll.getDeductions().compareTo(payroll.getBasicSalary()) > 0) {
			throw new IllegalArgumentException("Deductions cannot exceed basic salary");
		}

		if (payroll.getPresentDays() == null || payroll.getPresentDays() < 0 || payroll.getPresentDays() > 31) {
			throw new IllegalArgumentException("Invalid present days");
		}
	}

	// Prevent Duplicate Payroll
	private void checkDuplicatePayroll(Long employeeId, Integer month, Integer year, Long currentPayrollId) {

		List<Payroll> existingPayrolls = payrollRepository.findByEmployeeIdAndMonthAndYear(employeeId, month, year);

		for (Payroll existing : existingPayrolls) {

			if (currentPayrollId == null || !existing.getPayrollId().equals(currentPayrollId)) {

				throw new IllegalArgumentException("Payroll already exists for this employee and month");
			}
		}
	}
}
