package com.management.customer.dto;

import com.management.customer.enums.AccountStatus;
import com.management.customer.enums.AccountType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerRequest {

    @NotBlank
    @Size(min = 3, max = 100)
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "^[0-9]{10}$")
    private String phoneNo;

    @NotNull
    @Past
    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 3, max = 255)
    private String address;

    @NotNull
    private AccountType accountType;

    @NotNull
    private AccountStatus accountStatus;

}
