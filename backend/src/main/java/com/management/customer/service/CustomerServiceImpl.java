package com.management.customer.service;

import com.management.customer.dto.CustomerRequest;
import com.management.customer.dto.CustomerResponse;
import com.management.customer.exception.DuplicateEmailException;
import com.management.customer.model.Customer;
import com.management.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements  CustomerService{

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        if(customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email already exists.");
        }
        Customer newCustomer = new Customer(
                request.getFullName(),
                request.getEmail(),
                request.getPhoneNo(),
                request.getDateOfBirth(),
                request.getAccountType(),
                request.getAccountStatus(),
                request.getAddress()
                );
        return toResponse(customerRepository.save(newCustomer));
    }

    public CustomerResponse toResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phoneNo(customer.getPhoneNo())
                .accountType(customer.getAccountType())
                .accountStatus(customer.getAccountStatus())
                .address(customer.getAddress())
                .build();
    }

}
