package com.h3ydhruv.SpringbootWebTutorial.dto;

import com.h3ydhruv.SpringbootWebTutorial.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO  {
    private Long id;
    @NotNull(message = "Name is required ")
    @NotBlank(message = "Name can't be blank")
    private String name;

    @NotBlank(message = "Email can't be blank")
    @Email(message = "The entered email format isn't valid")
    private String email;

    @NotNull(message = "Age can't be null")
    @Min(value = 18, message = "The age can't be less than 18")
    @Max(value = 80, message = "The age can't be greater than 80")
    private Integer age;

    @NotBlank(message = "Role can't be blank")
    //@Pattern(regexp = "^(ADMIN|USER)$", message = "The role of employee can only be either ADMIN or USER")
    @EmployeeRoleValidation(message = "Role should be ADMIN or USER")
    private String role;

    @NotNull(message = "Salary of Employee can't be null")
    @Positive(message = "Salary can't be negative")
    @Min(value = 100, message = "salary can't be less than 100")
    private Integer salary;

    @PastOrPresent(message = "Date of joining can't be a future date")
    private LocalDate dateOfJoining;
    private Boolean isActive;
}
