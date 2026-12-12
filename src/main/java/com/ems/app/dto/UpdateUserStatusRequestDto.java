package com.ems.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserStatusRequestDto {

    @NotNull(message = "Enabled status is required")
    private Boolean enabled;
}