package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.iispl.enums.AccountStatus;

abstract public class Account {
	private String accountNumber;
	private LocalDate dateofOpened;
	private AccountStatus accountStatus;
	private BigDecimal accountBalance;
	private List<Transaction> transactions;
	
	//private List<Transaction> transactions;
	
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public Account(String accountNumber, LocalDate dateofOpened, AccountStatus accountStatus, BigDecimal accountBalance,
			List<Transaction> transactions) {
		super();
		this.accountNumber = accountNumber;
		this.dateofOpened = dateofOpened;
		this.accountStatus = accountStatus;
		this.accountBalance = accountBalance;
		this.transactions = transactions;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public LocalDate getDateofOpened() {
		return dateofOpened;
	}
	public void setDateofOpened(LocalDate dateofOpened) {
		this.dateofOpened = dateofOpened;
	}
	public AccountStatus getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(AccountStatus accountStatus) {
		this.accountStatus = accountStatus;
	}
	public BigDecimal getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(BigDecimal accountBalance) {
		this.accountBalance = accountBalance;
	}
	
	
	public List<Transaction> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}
	@Override
	public String toString() {
		return accountNumber+"         "+dateofOpened+"             "+accountStatus+"           "+accountBalance;
	}
	

}
