
package com.ems.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DesignationRequestDto {

    @NotBlank(message = "Designation name is required")
    private String name;

    private String description;
}
