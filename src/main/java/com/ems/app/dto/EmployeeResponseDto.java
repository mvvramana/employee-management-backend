
package com.ems.app.dto;

import com.ems.app.enums.EmployeeStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDto {

    private Long id;
    private String employeeCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDate joiningDate;
    private EmployeeStatus status;

    private Long departmentId;
    private String departmentName;

    private Long designationId;
    private String designationName;

    private Long managerId;
}
