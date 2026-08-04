package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.Customer;
import com.example.demo.mapper.CustomerMapper;
import com.example.demo.repository.CustomerRepository;

@Service
public class AccountService implements IAccountService {
	CustomerRepository customerRepository;

	public AccountService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	public void createAccount(CustomerDto customerDto) {
		Customer customer = new Customer();
		customerRepository.save(CustomerMapper.mapToCustomer(customerDto, customer));
	}

}
