package com.example.demo.mapper;

import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.Customer;

public class CustomerMapper {
	public static CustomerDto mapToCustomerDto(Customer customer, CustomerDto customerDto) {
		customerDto.setMobileNumber(customer.getMobileNumber());
		customerDto.setName(customer.getName());
		customerDto.setEmail(customer.getEmail());
		return customerDto;
	}

	public static Customer mapToCustomer(CustomerDto customerDto, Customer customer) {
		customer.setMobileNumber(customerDto.getMobileNumber());
		customer.setName(customerDto.getName());
		customer.setEmail(customerDto.getEmail());
		return customer;
	}
}
