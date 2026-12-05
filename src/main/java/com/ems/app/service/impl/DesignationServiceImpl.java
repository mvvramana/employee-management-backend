
package com.ems.app.service.impl;

import com.ems.app.dto.DesignationRequestDto;
import com.ems.app.dto.DesignationResponseDto;
import com.ems.app.entity.Designation;
import com.ems.app.exception.DuplicateResourceException;
import com.ems.app.exception.ResourceNotFoundException;
import com.ems.app.mapper.DesignationMapper;
import com.ems.app.repository.DesignationRepository;
import com.ems.app.service.DesignationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class DesignationServiceImpl implements DesignationService {

    private final DesignationRepository designationRepository;
    private final DesignationMapper designationMapper;

    @Override
    public DesignationResponseDto createDesignation(DesignationRequestDto dto) {

        log.info("Creating designation: {}", dto.getName());

        if (designationRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException(
                    "Designation already exists: " + dto.getName());
        }

        Designation designation = designationMapper.toEntity(dto);

        Designation savedDesignation = designationRepository.save(designation);

        log.info("Designation created successfully with ID: {}",
                savedDesignation.getId());

        return designationMapper.toResponseDto(savedDesignation);
    }

    @Override
    @Transactional(readOnly = true)
    public DesignationResponseDto getDesignationById(Long id) {

        log.info("Fetching designation with ID: {}", id);

        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Designation not found with ID: " + id));

        return designationMapper.toResponseDto(designation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DesignationResponseDto> getAllDesignations() {

        log.info("Fetching all designations");

        return designationRepository.findAll()
                .stream()
                .map(designationMapper::toResponseDto)
                .toList();
    }

    @Override
    public DesignationResponseDto updateDesignation(
            Long id, DesignationRequestDto dto) {

        log.info("Updating designation with ID: {}", id);

        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Designation not found with ID: " + id));

        designationRepository.findByName(dto.getName())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Designation already exists: " + dto.getName());
                });

        designation.setName(dto.getName());
        designation.setDescription(dto.getDescription());

        Designation updatedDesignation =
                designationRepository.save(designation);

        log.info("Designation updated successfully with ID: {}", id);

        return designationMapper.toResponseDto(updatedDesignation);
    }

    @Override
    public void deleteDesignation(Long id) {

        log.info("Deleting designation with ID: {}", id);

        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Designation not found with ID: " + id));

        designationRepository.delete(designation);

        log.info("Designation deleted successfully with ID: {}", id);
    }
}
