package com.iispl.utility;
import java.math.BigDecimal;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import com.iispl.model.Account;
import com.iispl.model.CurrentAccount;
import com.iispl.model.Customer;
import com.iispl.model.SavingAccount;
import com.iispl.model.Transaction;
import com.iispl.enums.AccountStatus;
import com.iispl.enums.TransactionType;
public class AccountCreation {
	
		static List<Account> accounts=new ArrayList<Account>();
		static List<Customer> customers=new ArrayList<Customer>();
		static Scanner scanner=new Scanner(System.in);
		
		/*****************--------------------------Creating new Account----------------------*/
		public static Account create(){
			System.out.println("Enter the Customer Code:");
			String customerCode=scanner.next();
			System.out.println("Enter the Customer Name");
			String customerName=scanner.next();
			System.out.println("ENTER THE ACCOUNT NUMBER:");
			String accountNumber=scanner.next();
			System.out.println("1.Saving Account \n2.Current Account");
			int choice=scanner.nextInt();
			scanner.nextLine();
			LocalDate date=LocalDate.now();
			AccountStatus accountStatus=AccountStatus.ACTIVE;
			System.out.println("ENTER THE AMOUNT:");
			BigDecimal balance=new BigDecimal(scanner.next());
			Account account=null;
			List<Transaction> transactions=new ArrayList<>();
			switch(choice) {
			case 1: {
				transactions.add(new Transaction(UUID.randomUUID().toString(),TransactionType.CREDIT,LocalDate.now(),balance));
			 Account savingAccount=new SavingAccount(accountNumber,date,accountStatus,balance,BigDecimal.valueOf(00.567),transactions);
			 account=savingAccount;	
			 
			} 
			break;
			case 2:{
				transactions.add(new Transaction(UUID.randomUUID().toString(),TransactionType.CREDIT,LocalDate.now(),balance));
				 Account currentAccount=new CurrentAccount(accountNumber,date,accountStatus,balance,BigDecimal.valueOf(00.567),transactions);
				 accounts.add(account);
				account=currentAccount;
			}
			break;
			}
			if(isCustomerExit(customerCode)==null) {
				ArrayList<Account> account1=new ArrayList<Account>();
				account1.add(account);
				Customer c=new Customer(customerCode,customerName,account1);
				customers.add(c);
			}
			else {
			Customer c=isCustomerExit(customerCode);
			c.getAccount().add(account);
			}
			 System.out.println("Account Added Successfully");
			return account;
		}
		
		
		
		
		/***********----------------to Display Account Details Using CustomerCode---------------******/

		public static void displayAccount() {
			System.out.println("Enter the CustomerCode:");
			String customerCode=scanner.next();
			boolean found=false;
			for(Customer customer:customers) {
				if(customer.getCustomerCode().equals(customerCode)) {
					found=true;
				System.out.println("Customer Code:"+customer.getCustomerCode()+"   "+"Customer Name:"+customer.getCustomerName());
				System.out.println("---------------------------------------");
				//System.out.println("Customer Name:"+customer.getCustomerName()+"       ");
				//System.out.print(customer.getAccount()+" ");
				List<Account> a=customer.getAccount();
				for(Account x:a) {
					
					System.out.println("Account Number:"+x.getAccountNumber());
					System.out.println("Account Balance:"+x.getAccountBalance());
					System.out.println("Account Status:"+x.getAccountStatus());
					System.out.println("---------------------------------------");
				}
				}
			}	
			if(found==false) {
				System.out.println(AccountStatus.ACCOUNT_NOT_FOUND);
			}
			
		
		}
		/************-----------WithDraw  Amount from Account---------------***********/
	
		public static void withDrawAmount() {
			System.out.println("Enter the Account Number:");
			String accountNumber=scanner.next();
			System.out.println("Enter the amount to withdraw:");
			BigDecimal amount=new BigDecimal(scanner.next());
			boolean found=false;
			for(Customer customer:customers) {
			for(Account account:customer.getAccount()) {	
					if(account.getAccountNumber().equalsIgnoreCase(accountNumber) && account.getAccountStatus()==AccountStatus.ACTIVE) {
						found=true;
						if(account.getAccountBalance().compareTo(amount)<0) {
							System.out.println(AccountStatus.INSUFFICIENT_BALANCE);
							return;
						}
						else {
					BigDecimal balance=account.getAccountBalance().subtract(amount);
					account.setAccountBalance(balance);
					System.out.println("Amount withdrawl Successfully:");
					Transaction transaction=new Transaction(UUID.randomUUID().toString(),TransactionType.CREDIT,LocalDate.now(),amount);
					account.getTransactions().add(transaction);
					return;
						}
				}
					
			}	
			}
			if(found==false) {
				System.out.println(AccountStatus.ACCOUNT_NOT_FOUND);
			}
			}
		
		
		/*******-------------------Method for Deposit Amount---------------------------*******/
	public static void depositAmount() {
			System.out.println("Enter the Account Number to Search:");
			String accountNumber=scanner.next();
			System.out.println("Enter the amount to Deposit:");
			BigDecimal amount=new BigDecimal(scanner.next());
			boolean found=false;
			for(Customer customer:customers) {
			List<Account> accounts=customer.getAccount();
			for(Account account:accounts) {		
				if(account.getAccountNumber().equalsIgnoreCase(accountNumber) && account.getAccountStatus()==AccountStatus.ACTIVE) {
					found=true;
					BigDecimal balance=account.getAccountBalance().add(amount);
					account.setAccountBalance(balance);
					System.out.println("Amount Deposited Successfully:");
					Transaction transaction=new Transaction(UUID.randomUUID().toString(),TransactionType.DEBIT,LocalDate.now(),amount);
					account.getTransactions().add(transaction);
					break;
				}
			}		
		}
			if(found==false) {
					System.out.println(AccountStatus.ACCOUNT_NOT_FOUND);
				
			}
			}
	/************-----------------------Method to Deactivate Account--------------------***********/
	
		public static void deactivateAccount() {
			System.out.println("Enter the Account Number to Deactivate:");
			String accountNumber=scanner.next();
			for(Customer customer:customers) {
				for(Account account:customer.getAccount()) {
				if(account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
					account.setAccountStatus(AccountStatus.IN_ACTIVE);
					System.out.println("Amount withdrawl Successfully:");
					break;
				}
				}
				
			}
			
		}
	
	/********----------------Method for Display All Transactions Using Account Number-----------******/
		
	public static void displayAllTransactions() {
		System.out.println("Enter the Account Number:");
		String accountNumber=scanner.next();
		boolean found=false;
		for(Customer customer:customers) {
			for(Account account:customer.getAccount()) {
				if(account.getAccountNumber().equals(accountNumber)) {
						found=true;
						TransactionService.diplayTransactionsOfAccount(account);
						return;
				}
			}	
		}
		if(!found) {
			System.out.println(AccountStatus.ACCOUNT_NOT_FOUND);
		}
		
	}
	
	
	
	
	/*******--------------------Display a Transaction---------------------------**********/
	
	public static void displayTransaction() {
		System.out.println("Enter the Transaction Id:");
		String transactionId=scanner.next();
		boolean found = false;
		for(Customer customer:customers) {
			for(Account account:customer.getAccount()) {
					for(Transaction transaction:account.getTransactions()) {
						if(transaction.getTransactionId().equals(transactionId)) {
							found=true;
						System.out.println("transaction Id:"+transaction.getTransactionId());
						System.out.println("transaction Date:"+transaction.getTransactionDate());
						System.out.println("transactionType:"+transaction.getTypeOfTransaction());
					}
					}
			}
			
		}
		if(!found) {
			System.out.println(TransactionType.INVALID_TRANSACTION_ID);
		}
		
	}
	
		public static Customer isCustomerExit(String cid) {
			for(Customer customer:customers) {
				if(customer.getCustomerCode().equals(cid)) {
					return customer;
				}
			
			}
			return null;
		}
		/***********-----------------Method for Create a Transaction ------------******/
		public static void createTransaction() {
			System.out.println("Enter the Account Number:");
			String accountNumber=scanner.next();
			System.out.println("Enter the Amount :");
			BigDecimal amount=new BigDecimal(scanner.next());
			boolean found=false;
			for(Customer customer:customers) {
				for(Account account:customer.getAccount()) {
						if(account.getAccountNumber().equals(accountNumber)) {
							account.setAccountBalance(account.getAccountBalance().subtract(amount));
							account.getTransactions().add(new Transaction(UUID.randomUUID().toString(),TransactionType.DEBIT,LocalDate.now(),amount));
							System.out.println("Amount Deducted Successfully");
							found=true;
							return;
						}
						}
				}
			
		}
	
}
