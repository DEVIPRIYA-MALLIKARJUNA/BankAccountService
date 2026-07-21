package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.iispl.enums.AccountStatus;

public class CurrentAccount extends Account {
	private BigDecimal gST;

	public CurrentAccount(String accountNumber, LocalDate dateofOpened, AccountStatus accountStatus,
			BigDecimal accountBalance,BigDecimal gST, List<Transaction> transactions) {
		super(accountNumber, dateofOpened, accountStatus, accountBalance, transactions);
		this.gST = gST;
	}

	public BigDecimal getGST() {
		return gST;
	}

	public void setGST(BigDecimal gST) {
		gST = gST;
	}
	

}
