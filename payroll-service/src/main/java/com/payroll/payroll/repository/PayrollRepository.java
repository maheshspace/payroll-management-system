
package com.payroll.payroll.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payroll.payroll.entity.Payroll;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    // Find all payroll records of an employee
    List<Payroll> findByEmployeeId(Long employeeId);

    // Find payroll records for a particular month and year
    List<Payroll> findByMonthAndYear(Integer month, Integer year);

    // Find payroll for an employee in a particular month and year
    List<Payroll> findByEmployeeIdAndMonthAndYear(
            Long employeeId, Integer month, Integer year);
}
