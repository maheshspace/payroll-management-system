
package com.payroll.attendance.service;

import java.util.List;

import java.time.LocalDate;

import com.payroll.attendance.entity.Attendance;

public interface AttendanceService {

    Attendance saveAttendance(Attendance attendance);

    List<Attendance> getAllAttendance();

    Attendance getAttendanceById(Long id);

    Attendance updateAttendance(Long id, Attendance attendance);

    void deleteAttendance(Long id);
    
    long getPresentDays(
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate
    );
}
