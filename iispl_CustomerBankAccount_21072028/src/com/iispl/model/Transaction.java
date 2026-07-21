package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.TransactionType;

public class Transaction {
	private String transactionId;
	private TransactionType typeOfTransaction;
	private LocalDate transactionDate;
	private BigDecimal amount;
	public Transaction(String transactionId, TransactionType typeOfTransaction, LocalDate transactionDate,BigDecimal amount) {
		this.transactionId = transactionId;
		this.typeOfTransaction = typeOfTransaction;
		this.transactionDate = transactionDate;
		this.amount=amount;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public TransactionType getTypeOfTransaction() {
		return typeOfTransaction;
	}
	public void setTypeOfTransaction(TransactionType typeOfTransaction) {
		this.typeOfTransaction = typeOfTransaction;
	}
	public LocalDate getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	
	

}
