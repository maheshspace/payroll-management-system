
package com.payroll.attendance.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.attendance.entity.Attendance;
import com.payroll.attendance.repository.AttendanceRepository;
import com.payroll.attendance.service.AttendanceService;

import java.time.LocalDate;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    @Override
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found with ID: " + id));
    }

    @Override
    public Attendance updateAttendance(Long id, Attendance attendance) {

        Attendance existingAttendance = getAttendanceById(id);

        existingAttendance.setEmployeeId(attendance.getEmployeeId());
        existingAttendance.setAttendanceDate(attendance.getAttendanceDate());
        existingAttendance.setStatus(attendance.getStatus());

        return attendanceRepository.save(existingAttendance);
    }

    @Override
    public void deleteAttendance(Long id) {

        Attendance attendance = getAttendanceById(id);

        attendanceRepository.delete(attendance);
    }
    
    @Override
    public long getPresentDays(
            Long employeeId,
            LocalDate startDate,
            LocalDate endDate) {

        return attendanceRepository
                .countByEmployeeIdAndAttendanceDateBetweenAndStatusIgnoreCase(
                        employeeId,
                        startDate,
                        endDate,
                        "PRESENT"
                );
    }
}
