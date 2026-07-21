package com.iispl.model;

import java.math.BigDecimal;

public class ChequeProcessingRequest {
	private String chequeNumber;
	private String accountNumber;
	private BigDecimal chequeAmount;
	private BigDecimal accountBalance;
	private String accountStatus;
	
	public ChequeProcessingRequest(String chequeNumber, String accountNumber, BigDecimal chequeAmount, BigDecimal accountBalance,
			String accountStatus) {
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
	public String getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(String actvieStatus) {
		this.accountStatus = actvieStatus;
	}
	
	
	

}
