
package com.ems.app.mapper;

import com.ems.app.dto.DepartmentRequestDto;
import com.ems.app.dto.DepartmentResponseDto;
import com.ems.app.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequestDto dto) {
        return Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .status(true)
                .build();
    }

    public DepartmentResponseDto toResponseDto(Department department) {
        return DepartmentResponseDto.builder()
                .id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .status(department.getStatus())
                .build();
    }
}
