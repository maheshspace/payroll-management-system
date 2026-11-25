
package com.payroll.payroll.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.payroll.payroll.entity.Payroll;
import com.payroll.payroll.service.PayrollService;
import com.payroll.payroll.client.EmployeeClient;
import com.payroll.payroll.dto.EmployeeResponse;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {

    private final PayrollService payrollService;
    
    //
    private final EmployeeClient employeeClient;

    // Constructor Injection
    public PayrollController(
            PayrollService payrollService,
            EmployeeClient employeeClient) {

        this.payrollService = payrollService;
        this.employeeClient = employeeClient;
    }

    // Generate Payroll
    @PostMapping
    public Payroll generatePayroll(@RequestBody Payroll payroll) {
        return payrollService.generatePayroll(payroll);
    }

    // Get All Payroll Records
    @GetMapping
    public List<Payroll> getAllPayrolls() {
        return payrollService.getAllPayrolls();
    }

    // Get Payroll By ID
    @GetMapping("/{id}")
    public Payroll getPayrollById(@PathVariable Long id) {
        return payrollService.getPayrollById(id);
    }

    // Get Payroll By Employee ID
    @GetMapping("/employee/{employeeId}")
    public List<Payroll> getPayrollByEmployeeId(
            @PathVariable Long employeeId) {

        return payrollService.getPayrollByEmployeeId(employeeId);
    }

    // Get Payroll By Month and Year
    @GetMapping("/period")
    public List<Payroll> getPayrollByMonthAndYear(
            @RequestParam Integer month,
            @RequestParam Integer year) {

        return payrollService.getPayrollByMonthAndYear(month, year);
    }

    // Update Payroll
    @PutMapping("/{id}")
    public Payroll updatePayroll(
            @PathVariable Long id,
            @RequestBody Payroll payroll) {

        return payrollService.updatePayroll(id, payroll);
    }

    // Delete Payroll
    @DeleteMapping("/{id}")
    public String deletePayroll(@PathVariable Long id) {

        payrollService.deletePayroll(id);

        return "Payroll deleted successfully";
    }
    
    //
    @GetMapping("/employee-details/{employeeId}")
    public EmployeeResponse getEmployeeDetails(
            @PathVariable Long employeeId) {

        return employeeClient.getEmployeeById(employeeId);
    }
}
