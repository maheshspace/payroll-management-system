
package com.payroll.payroll.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
    name = "attendance-service",
    url = "${attendance.service.url}"
)
public interface AttendanceClient {

    @GetMapping("/api/attendance/employee/{employeeId}/present-days")
    Long getPresentDays(
            @PathVariable("employeeId") Long employeeId,
            @RequestParam("month") Integer month,
            @RequestParam("year") Integer year
    );
}
