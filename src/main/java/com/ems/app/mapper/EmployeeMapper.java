
package com.ems.app.mapper;

import org.springframework.stereotype.Component;

import com.ems.app.dto.EmployeeRequestDto;
import com.ems.app.dto.EmployeeResponseDto;
import com.ems.app.entity.Department;
import com.ems.app.entity.Designation;
import com.ems.app.entity.Employee;
import com.ems.app.enums.EmployeeStatus;

@Component
public class EmployeeMapper {

    public Employee toEntity(
            EmployeeRequestDto dto,
            Department department,
            Designation designation,
            Employee manager) {

        return Employee.builder()
                .employeeCode(dto.getEmployeeCode())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .joiningDate(dto.getJoiningDate())
                .status(EmployeeStatus.ACTIVE)
                .department(department)
                .designation(designation)
                .manager(manager)
                .build();
    }

    public EmployeeResponseDto toResponseDto(Employee employee) {
        return EmployeeResponseDto.builder()
                .id(employee.getId())
                .employeeCode(employee.getEmployeeCode())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .joiningDate(employee.getJoiningDate())
                .status(employee.getStatus())
                .departmentId(employee.getDepartment().getId())
                .departmentName(employee.getDepartment().getName())
                .designationId(employee.getDesignation().getId())
                .designationName(employee.getDesignation().getName())
                .managerId(employee.getManager() != null
                        ? employee.getManager().getId() : null)
                .build();
    }
}
