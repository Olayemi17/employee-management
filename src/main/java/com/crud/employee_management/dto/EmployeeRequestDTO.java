package com.crud.employee_management.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
@Setter
@Valid
@NoArgsConstructor
public class EmployeeRequestDTO {



    @NotBlank(message = "Full name must be more than 3 words")
    @Size(min = 3)
    private String fullName;

    @NotBlank(message = "Email must be an actual email")
    @Email
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^(\\+?[1-9]\\d{1,14}|0\\d{9,10})$",
            message = "Invalid phone number format"
    )
    private String phoneNumber;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Position is required")
    private String position;

//    @NotBlank(message = "Salary field can't be left blank")
    @NotNull
    @Positive
    private BigDecimal salary;



}
