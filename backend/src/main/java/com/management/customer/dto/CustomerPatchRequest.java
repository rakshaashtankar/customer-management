package com.management.customer.dto;

import com.management.customer.enums.AccountStatus;
import com.management.customer.enums.AccountType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerPatchRequest {

    @Size(min = 3, max = 100)
    private String fullName;

    @Email
    private String email;

    @Pattern(regexp = "^[0-9]{10}$")
    private String phoneNo;

    @Past
    private LocalDate dateOfBirth;

    private AccountType accountType;

    private AccountStatus accountStatus;

    @Size(min = 3, max = 255)
    private String address;
}
