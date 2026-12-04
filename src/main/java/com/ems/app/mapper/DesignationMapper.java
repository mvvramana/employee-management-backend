
package com.ems.app.mapper;

import com.ems.app.dto.DesignationRequestDto;
import com.ems.app.dto.DesignationResponseDto;
import com.ems.app.entity.Designation;
import org.springframework.stereotype.Component;

@Component
public class DesignationMapper {

    public Designation toEntity(DesignationRequestDto dto) {
        return Designation.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .status(true)
                .build();
    }

    public DesignationResponseDto toResponseDto(Designation designation) {
        return DesignationResponseDto.builder()
                .id(designation.getId())
                .name(designation.getName())
                .description(designation.getDescription())
                .status(designation.getStatus())
                .build();
    }
}
