package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;

@RestController
@RequestMapping("/api")
public class AccountsController {

	@GetMapping("/account")
	public String getAccounts() {
		return "Hi from account controller";
	}
}
