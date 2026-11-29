package com.management.customer.service;

import com.management.customer.dto.CustomerRequest;
import com.management.customer.dto.CustomerResponse;
import org.springframework.stereotype.Service;


public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
}
