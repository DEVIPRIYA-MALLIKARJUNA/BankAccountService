package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.iispl.enums.AccountStatus;

public class SavingAccount extends Account {
	private BigDecimal rOI;

	public SavingAccount(String accountNumber, LocalDate dateofOpened, AccountStatus accountStatus,
			BigDecimal accountBalance,BigDecimal rOI, List<Transaction> transactions) {
		super(accountNumber, dateofOpened, accountStatus, accountBalance, transactions);
		this.rOI = rOI;
	}

	public BigDecimal getROI() {
		return rOI;
	}

	public void setROI(BigDecimal rOI) {
		rOI = rOI;
	}
	
	}
