
package com.ems.app.service;

import com.ems.app.dto.DesignationRequestDto;
import com.ems.app.dto.DesignationResponseDto;

import java.util.List;

public interface DesignationService {

    DesignationResponseDto createDesignation(DesignationRequestDto dto);

    DesignationResponseDto getDesignationById(Long id);

    List<DesignationResponseDto> getAllDesignations();

    DesignationResponseDto updateDesignation(Long id, DesignationRequestDto dto);

    void deleteDesignation(Long id);
}
