
package com.ems.app.service.impl;

import com.ems.app.dto.EmployeeRequestDto;
import com.ems.app.dto.EmployeeResponseDto;
import com.ems.app.entity.*;
import com.ems.app.enums.EmployeeStatus;
import com.ems.app.exception.DuplicateResourceException;
import com.ems.app.exception.ResourceNotFoundException;
import com.ems.app.mapper.EmployeeMapper;
import com.ems.app.repository.*;
import com.ems.app.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto dto) {

        log.info("Creating employee with code: {}", dto.getEmployeeCode());

        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "Employee email already exists: " + dto.getEmail());
        }

        if (employeeRepository.existsByEmployeeCode(dto.getEmployeeCode())) {
            throw new DuplicateResourceException(
                    "Employee code already exists: " + dto.getEmployeeCode());
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + dto.getDepartmentId()));

        Designation designation = designationRepository.findById(dto.getDesignationId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Designation not found with ID: " + dto.getDesignationId()));

        Employee manager = null;

        if (dto.getManagerId() != null) {
            manager = employeeRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Manager not found with ID: " + dto.getManagerId()));
        }

        Employee employee = employeeMapper.toEntity(
                dto, department, designation, manager);

        Employee savedEmployee = employeeRepository.save(employee);

        log.info("Employee created successfully with ID: {}", savedEmployee.getId());

        return employeeMapper.toResponseDto(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDto getEmployeeById(Long id) {

        log.info("Fetching employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        return employeeMapper.toResponseDto(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDto> getAllEmployees() {

        log.info("Fetching all employees");

        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toResponseDto)
                .toList();
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto dto) {

        log.info("Updating employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employeeRepository.findByEmail(dto.getEmail())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Employee email already exists: " + dto.getEmail());
                });

        employeeRepository.findByEmployeeCode(dto.getEmployeeCode())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Employee code already exists: " + dto.getEmployeeCode());
                });

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + dto.getDepartmentId()));

        Designation designation = designationRepository.findById(dto.getDesignationId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Designation not found with ID: " + dto.getDesignationId()));

        Employee manager = null;

        if (dto.getManagerId() != null) {
            if (dto.getManagerId().equals(id)) {
                throw new IllegalArgumentException(
                        "Employee cannot be their own manager");
            }

            manager = employeeRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Manager not found with ID: " + dto.getManagerId()));
        }

        employee.setEmployeeCode(dto.getEmployeeCode());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setManager(manager);

        Employee updatedEmployee = employeeRepository.save(employee);

        log.info("Employee updated successfully with ID: {}", id);

        return employeeMapper.toResponseDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        log.info("Deleting employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employee.setStatus(EmployeeStatus.INACTIVE);
        employeeRepository.save(employee);

        log.info("Employee deactivated successfully with ID: {}", id);
    }
}
