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
import com.ems.app.dto.DesignationRequestDto;
import com.ems.app.dto.DesignationResponseDto;
import com.ems.app.service.DesignationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/designations")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'HR')")
public class DesignationController {

    private final DesignationService designationService;

    @PostMapping
    public ResponseEntity<ApiResponse<DesignationResponseDto>> createDesignation(
            @Valid @RequestBody DesignationRequestDto dto) {

        log.info("REST request to create designation");

        DesignationResponseDto response =
                designationService.createDesignation(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<DesignationResponseDto>builder()
                        .success(true)
                        .message("Designation created successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DesignationResponseDto>> getDesignationById(
            @PathVariable Long id) {

        log.info("REST request to fetch designation ID: {}", id);

        DesignationResponseDto response =
                designationService.getDesignationById(id);

        return ResponseEntity.ok(
                ApiResponse.<DesignationResponseDto>builder()
                        .success(true)
                        .message("Designation fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DesignationResponseDto>>> getAllDesignations() {

        log.info("REST request to fetch all designations");

        List<DesignationResponseDto> response =
                designationService.getAllDesignations();

        return ResponseEntity.ok(
                ApiResponse.<List<DesignationResponseDto>>builder()
                        .success(true)
                        .message("Designations fetched successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DesignationResponseDto>> updateDesignation(
            @PathVariable Long id,
            @Valid @RequestBody DesignationRequestDto dto) {

        log.info("REST request to update designation ID: {}", id);

        DesignationResponseDto response =
                designationService.updateDesignation(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<DesignationResponseDto>builder()
                        .success(true)
                        .message("Designation updated successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDesignation(
            @PathVariable Long id) {

        log.info("REST request to delete designation ID: {}", id);

        designationService.deleteDesignation(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Designation deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }
}
