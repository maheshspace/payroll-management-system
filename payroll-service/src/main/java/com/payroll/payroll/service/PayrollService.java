
package com.payroll.payroll.service;

import java.util.List;

import com.payroll.payroll.entity.Payroll;

public interface PayrollService {

    // Generate payroll
    Payroll generatePayroll(Payroll payroll);

    // Get all payroll records
    List<Payroll> getAllPayrolls();

    // Get payroll by payroll ID
    Payroll getPayrollById(Long payrollId);

    // Get payroll records by employee ID
    List<Payroll> getPayrollByEmployeeId(Long employeeId);

    // Get payroll by month and year
    List<Payroll> getPayrollByMonthAndYear(
            Integer month, Integer year);

    // Update payroll
    Payroll updatePayroll(Long payrollId, Payroll payroll);

    // Delete payroll
    void deletePayroll(Long payrollId);
}
