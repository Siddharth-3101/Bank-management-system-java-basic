package com.wipro.bank.service;

import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.acc.RDAccount;
public class BankService {
	public boolean validateData(float principal,int tenure,int age,String gender) {
		try {
		if(principal>=500 &&(tenure==5||tenure==10)&&(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female"))&& (age>1 &&age<100)) {
			return true;
		}
		else {
		 throw new BankValidationException();
	    }
		}
		catch(BankValidationException e) {
			return false;
		}
  }
	public void calculate(float principal,int tenure,int age,String gender) {
		if(validateData(principal,tenure,age,gender)) {
			RDAccount racc=new RDAccount(tenure,principal);
			racc.setInterest(age, gender);
			float InterestVal=racc.calculateInterest();
			System.out.println("Interest value is:"+InterestVal);
			float amtdep=racc.calculateAmountDeposited();
			System.out.println("Amount deposited is:"+amtdep);
			float maturityamt=racc.calculateMaturityAmount(amtdep, InterestVal);
			System.out.println("Maturity amount:"+maturityamt);
		}
		else {
			System.out.println("The given values are not valid");
		}
	}
}
