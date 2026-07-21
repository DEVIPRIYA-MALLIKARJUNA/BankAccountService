package com.iispl.utility;

import java.time.LocalDate;

import com.iispl.enums.TransactionType;
import com.iispl.model.Account;
import com.iispl.model.Transaction;

public class TransactionService {
	public static void diplayTransactionsOfAccount(Account account) {
		System.out.println("---------------------------------------------------------------------------------------------------------------");
		System.out.printf("%-36s %-15s %-12s %-15s%n",
		        "Transaction ID", "Date", "Type", "Amount");
		System.out.println("---------------------------------------------------------------------------------------------------------------");

		for (Transaction transaction : account.getTransactions()) {
		    System.out.printf("%-36s %-15s %-12s %-15.2f%n",
		            transaction.getTransactionId(),
		            transaction.getTransactionDate(),
		            transaction.getTypeOfTransaction(),
		            transaction.getAmount().doubleValue()
		           );
		}

		System.out.println("---------------------------------------------------------------------------------------------------------------");
		
	}
	
	public static void displayTransaction(Account account,String transactionId) {
		for(Transaction transaction:account.getTransactions()) {
			if(transaction.getTransactionId().equals(transactionId)) {
			System.out.println(transaction.getTransactionId()+" "+transaction.getTransactionDate()+" "+transaction.getTypeOfTransaction());
		}
		}
		
	}

}
