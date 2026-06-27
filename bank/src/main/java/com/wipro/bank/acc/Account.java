package com.wipro.bank.acc;

public abstract class Account {
	int tenure;
	float principal;
	float rateOfInterest;
	public void setInterest(int age,String gender)
	{
		if(gender.equals("male"))
		{
			if(age<60)
			{
				this.rateOfInterest=(float) 9.8;
			}
			else
			{
				this.rateOfInterest=(float) 10.5;
			}
		}
		else {
			if(age<58)
			{
				this.rateOfInterest=(float) 10.2;
			}
			else
			{
				this.rateOfInterest=(float) 10.8;
			}
		}
	}

	public float calculateMaturityAmount(float totalPrincipleDeposited,float maturityInterest)
	{
		return totalPrincipleDeposited+maturityInterest;
	}
	public abstract float calculateInterest();
	public abstract float calculateAmountDeposited();
}
