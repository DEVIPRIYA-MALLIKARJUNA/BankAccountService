package com.iispl.model;

import java.util.List;

public class Customer {
	private String customerCode;
	private String customerName;
	private List<Account> account;
	public Customer(String customerCode, String customerName, List<Account> account) {
		super();
		this.customerCode = customerCode;
		this.customerName = customerName;
		this.account = account;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<Account> getAccount() {
		return account;
	}
	public void setAccount(List<Account> account) {
		this.account = account;
	}


	

}
