package com.iispl.main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

import com.iispl.model.Account;
import com.iispl.model.Customer;
import com.iispl.enums.AccountStatus;
import com.iispl.utility.AccountCreation;
import com.iispl.utility.TransactionService;
public class AccountMain {
	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	char choice;
	Account account=null;
	do {
	System.out.println("1.Admin, 2.User");
	int operator=scanner.nextInt();
	switch(operator) {
	case 1:
	{	
	System.out.println("1.Creat a Account, 2.Display Account, 3.Deactivate, 4.Display All Transaction,5.Display a Transaction,6.create a Transaction");
	int option=scanner.nextInt();
	switch(option) {
	case 1: {	
		account=AccountCreation.create();
		break;
	}
	case 2:{
		AccountCreation.displayAccount();
		break;
	}
	case 3: {
		AccountCreation.deactivateAccount();
		break;
	}
	case 4:AccountCreation.displayAllTransactions();
		break;
	case 5:AccountCreation.displayTransaction();
	break;	
	case 6:
		AccountCreation.createTransaction();
		break;
	}
	}
	break;
	case 2:{
			System.out.println("1.Withdraw ,2.Deposit");
			int option=scanner.nextInt();
			switch(option) {
			case 1:
				AccountCreation.withDrawAmount();
				break;
			case 2:
				AccountCreation.depositAmount();
				break;
			}
	}
	break;
	}
	System.out.println("Menu-(y/n):");
	choice=scanner.next().charAt(0);
	}
	while(choice=='y');
	}
}
	
