package com.iispl.main;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.iispl.model.ChequeProcessingRequest;
import com.iispl.utility.ChequeService;

import enums.CheckProcessingResult;

public class CheckMain {

	public static void main(String[] args) {
		List<ChequeProcessingRequest> cheque=new ArrayList<ChequeProcessingRequest>();
		cheque.add(new ChequeProcessingRequest("ACC12348","SBN7389373368",new BigDecimal("10000"),new BigDecimal("100000"),"active"));
		cheque.add(new ChequeProcessingRequest("ACC12343988","SBN738",new BigDecimal("20000"),new BigDecimal("30000"),"active"));
		cheque.add(new ChequeProcessingRequest("ACC1212778","SBN7389378768",new BigDecimal("30000"),new BigDecimal("50000"),"active"));
		cheque.add(new ChequeProcessingRequest("ACC1097678","SBN73898768",new BigDecimal("40000"),new BigDecimal("98000"),"active"));
		cheque.add(new ChequeProcessingRequest("ACC1205678","SBN73893778",new BigDecimal("70000"),new BigDecimal("50000"),"active"));
		chequeValidation(cheque);
	
		}	

	public static void chequeValidation(List<ChequeProcessingRequest> chequeList) {

	    chequeList.forEach(cheque -> {

	        CheckProcessingResult result;

	        if ((result = ChequeService.isValidateChequeNumber(cheque)) != null) {
	            System.out.println(result);
	        }
	        else if ((result = ChequeService.isValidateAccountNumber(cheque)) != null) {
	            System.out.println(result);
	        }
	        else if ((result = ChequeService.isValidateChequeAmount(cheque)) != null) {
	            System.out.println(result);
	        }
	        else if((result = ChequeService.isValidateAccountStatus(cheque)) != null) {
	        	System.out.println(result);
	        }
	        else if((result = ChequeService.isValidateBalance(cheque)) != null) {
	        	 System.out.println(result);
	        }
	        else {
	            System.out.println(CheckProcessingResult.CHEQUE_ELIGIBLE_FOR_PROCESSING);
	        }
	    });
	}

}
