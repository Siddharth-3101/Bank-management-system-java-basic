package com.wipro.bank.acc;

public class RDAccount extends Account{
	public RDAccount (int tenure,float principal)
	{
		this.tenure=tenure;
		this.principal=principal;
		
	}
	public float calculateAmountDeposited()
	{
		return this.principal*this.tenure*12;
	}
	@Override
	public float calculateInterest() {
		return ((principal * tenure * rateOfInterest) / 100);
		}
}
