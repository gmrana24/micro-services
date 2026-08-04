package com.example.demo.mapper;

import com.example.demo.dto.AccountDto;
import com.example.demo.entity.Account;

public class AccountMapper {
	public static AccountDto mapToAccountDto(Account account, AccountDto accountDto) {
		accountDto.setAccountNumber(account.getAccountNumber());
		accountDto.setAccountType(account.getAccountType());
		accountDto.setBranchAddress(account.getBranchAddress());
		return accountDto;
	}

	public static Account mapToAccount(AccountDto accountDto, Account account) {
		account.setAccountType(accountDto.getAccountType());
		account.setBranchAddress(accountDto.getBranchAddress());
		account.setAccountNumber(accountDto.getAccountNumber());
		return account;
	}
}
