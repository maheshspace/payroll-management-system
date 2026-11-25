
package com.payroll.payroll.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.payroll.payroll.dto.EmployeeResponse;

@FeignClient(
    name = "employee-service",
    url = "${employee.service.url}"
)
public interface EmployeeClient {

    @GetMapping("/api/employees/{employeeId}")
    EmployeeResponse getEmployeeById(
            @PathVariable("employeeId") Long employeeId
    );
}
