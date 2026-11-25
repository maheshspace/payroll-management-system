
package com.payroll.attendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payroll.attendance.entity.Attendance;

import java.time.LocalDate;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	long countByEmployeeIdAndAttendanceDateBetweenAndStatusIgnoreCase(
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate,
            String status
    );
}
