package com.management.customer.dto;

import com.management.customer.enums.AccountStatus;
import com.management.customer.enums.AccountType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class CustomerResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNo;
    private LocalDate dateOfBirth;
    private AccountType accountType;
    private AccountStatus accountStatus;
    private String address;
}