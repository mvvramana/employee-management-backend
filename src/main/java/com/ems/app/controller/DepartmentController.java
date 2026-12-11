package com.ems.app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.app.dto.ApiResponse;
import com.ems.app.dto.DepartmentRequestDto;
import com.ems.app.dto.DepartmentResponseDto;
import com.ems.app.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HR')")
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> createDepartment(
            @Valid @RequestBody DepartmentRequestDto dto) {

        log.info("REST request to create department");

        DepartmentResponseDto response =
                departmentService.createDepartment(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<DepartmentResponseDto>builder()
                        .success(true)
                        .message("Department created successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> getDepartmentById(
            @PathVariable Long id) {

        log.info("REST request to fetch department ID: {}", id);

        DepartmentResponseDto response =
                departmentService.getDepartmentById(id);

        return ResponseEntity.ok(
                ApiResponse.<DepartmentResponseDto>builder()
                        .success(true)
                        .message("Department fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponseDto>>> getAllDepartments() {

        log.info("REST request to fetch all departments");

        List<DepartmentResponseDto> response =
                departmentService.getAllDepartments();

        return ResponseEntity.ok(
                ApiResponse.<List<DepartmentResponseDto>>builder()
                        .success(true)
                        .message("Departments fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDto dto) {

        log.info("REST request to update department ID: {}", id);

        DepartmentResponseDto response =
                departmentService.updateDepartment(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<DepartmentResponseDto>builder()
                        .success(true)
                        .message("Department updated successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDepartment(
            @PathVariable Long id) {

        log.info("REST request to delete department ID: {}", id);

        departmentService.deleteDepartment(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Department deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }
}
