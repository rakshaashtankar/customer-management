package com.management.customer.model;

import com.management.customer.dto.CustomerPatchRequest;
import com.management.customer.enums.AccountStatus;
import com.management.customer.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@NoArgsConstructor
@Getter
public class Customer {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String phoneNo;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus accountStatus;

    public Customer(
            String fullName,
            String email,
            String phone,
            LocalDate dateOfBirth,
            AccountType accountType,
            AccountStatus status,
            String address) {

        this.fullName = fullName;
        this.email = email;
        this.phoneNo = phone;
        this.dateOfBirth = dateOfBirth;
        this.accountType = accountType;
        this.accountStatus = status;
        this.address = address;
    }

    // Controlled update method
    public void updateDetails(
            String fullName,
            String phone,
            LocalDate dateOfBirth,
            AccountType accountType,
            AccountStatus status,
            String address) {

        this.fullName = fullName;
        this.phoneNo = phone;
        this.dateOfBirth = dateOfBirth;
        this.accountType = accountType;
        this.accountStatus = status;
        this.address = address;
    }

    public void updatePartial(CustomerPatchRequest request) {
        if (request.getFullName() != null)
            this.fullName = request.getFullName();

        if (request.getEmail() != null)
            this.email = request.getEmail();

        if (request.getPhoneNo() != null)
            this.phoneNo = request.getPhoneNo();

        if (request.getDateOfBirth() != null)
            this.dateOfBirth = request.getDateOfBirth();

        if (request.getAccountType() != null)
            this.accountType = request.getAccountType();

        if (request.getAccountStatus() != null)
            this.accountStatus = request.getAccountStatus();

        if (request.getAddress() != null)
            this.address = request.getAddress();
    }
}
