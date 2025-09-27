package com.project.model;

public class SavingsAccount extends Account{

	private static final double MIN_BALANCE = 1000.00;

	public SavingsAccount(String accnumber, Customer customer, double balance) {
		super(accnumber, customer, balance);
		
	}

	@Override
	public void withdraw(double amount) {
		if(getBalance()-amount>=MIN_BALANCE) {
			setBalance(getBalance() -amount);
			System.out.println("Withdraw Successfully............................");
		}
		else {
			System.out.println("Transaction declined due to insufficient funds.......");
		}
		
	}
	
	

}
