
package com.ems.app.service.impl;

import com.ems.app.dto.DepartmentRequestDto;
import com.ems.app.dto.DepartmentResponseDto;
import com.ems.app.entity.Department;
import com.ems.app.exception.DuplicateResourceException;
import com.ems.app.exception.ResourceNotFoundException;
import com.ems.app.mapper.DepartmentMapper;
import com.ems.app.repository.DepartmentRepository;
import com.ems.app.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {

        log.info("Creating department: {}", dto.getName());

        if (departmentRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException(
                    "Department already exists: " + dto.getName());
        }

        Department department = departmentMapper.toEntity(dto);

        Department savedDepartment = departmentRepository.save(department);

        log.info("Department created successfully with ID: {}",
                savedDepartment.getId());

        return departmentMapper.toResponseDto(savedDepartment);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponseDto getDepartmentById(Long id) {

        log.info("Fetching department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        return departmentMapper.toResponseDto(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponseDto> getAllDepartments() {

        log.info("Fetching all departments");

        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponseDto)
                .toList();
    }

    @Override
    public DepartmentResponseDto updateDepartment(
            Long id, DepartmentRequestDto dto) {

        log.info("Updating department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        departmentRepository.findByName(dto.getName())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Department already exists: " + dto.getName());
                });

        department.setName(dto.getName());
        department.setDescription(dto.getDescription());

        Department updatedDepartment = departmentRepository.save(department);

        log.info("Department updated successfully with ID: {}", id);

        return departmentMapper.toResponseDto(updatedDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {

        log.info("Deleting department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        departmentRepository.delete(department);

        log.info("Department deleted successfully with ID: {}", id);
    }
}
