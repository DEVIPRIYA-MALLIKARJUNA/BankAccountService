package com.iispl.dto;

import java.math.BigDecimal;

import enums.AccountStatus;

public class ChequeProcessingRequest {
	private String chequeNumber;
	private String accountNumber;
	private BigDecimal chequeAmount;
	private BigDecimal accountBalance;
	private AccountStatus accountStatus;
	
	public ChequeProcessingRequest(String chequeNumber, String accountNumber, BigDecimal chequeAmount, BigDecimal accountBalance,
			AccountStatus accountStatus) {
		super();
		this.chequeNumber = chequeNumber;
		this.accountNumber = accountNumber;
		this.chequeAmount = chequeAmount;
		this.accountBalance = accountBalance;
		this.accountStatus = accountStatus;
	}
	public String getChequeNumber() {
		return chequeNumber;
	}
	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public BigDecimal getChequeAmount() {
		return chequeAmount;
	}
	public void setChequeAmount(BigDecimal chequeAmount) {
		this.chequeAmount = chequeAmount;
	}
	public BigDecimal getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(BigDecimal accountBalance) {
		this.accountBalance = accountBalance;
	}
	public AccountStatus getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(AccountStatus actvieStatus) {
		this.accountStatus = actvieStatus;
	}
	
	
	

}
