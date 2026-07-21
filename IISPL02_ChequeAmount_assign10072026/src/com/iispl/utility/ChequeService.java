package com.iispl.utility;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.iispl.model.ChequeProcessingRequest;

import enums.AccountStatus;
import enums.CheckProcessingResult;

public class ChequeService {


	/*---------Validating the Cheque is eligible or Not------------*/
	public static CheckProcessingResult isValidateChequeNumber(ChequeProcessingRequest cheque) {
		if(cheque.getChequeNumber().length()<10) {
			return CheckProcessingResult.INVALID_CHEQUE_NUMBER;
		}
		return null;
		
	}
	public static CheckProcessingResult isValidateAccountNumber(ChequeProcessingRequest cheque) {
		if(cheque.getChequeNumber().length()<10) {
			return CheckProcessingResult.INVALID_ACCOUNT_NUMBER;
		}
		return null;
		
	}
	
	public static CheckProcessingResult isValidateChequeAmount(ChequeProcessingRequest cheque) {
	    if (cheque.getChequeAmount().compareTo(BigDecimal.ZERO) <= 0) {
	        return CheckProcessingResult.INVALID_CHEQUE_AMOUNT;
	    }
	    return null;
	}
	public static CheckProcessingResult isValidateAccountStatus(ChequeProcessingRequest cheque) {
	    if (!cheque.getAccountStatus().equals("active")) {
	        return CheckProcessingResult.ACCOUNT_INACTIVE;
	    }
	    return null;
	}

	public static CheckProcessingResult isValidateBalance(ChequeProcessingRequest cheque) {
	    if (cheque.getAccountBalance().compareTo(cheque.getChequeAmount()) < 0) {
	    	return CheckProcessingResult.INSUFFICIENT_BALANCE;
	    }
	    return null;
	}
			




}
