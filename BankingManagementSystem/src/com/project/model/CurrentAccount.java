package com.project.model;

public class CurrentAccount extends Account {
	private static final double OVER_DRAFT_LIMIT=1000.00;
	public CurrentAccount(String accnumber, Customer customer, double balance) {
		super(accnumber, customer, balance);
	}

	@Override
	public void withdraw(double amount) {
		if(getBalance()-amount >= OVER_DRAFT_LIMIT) {
			setBalance(getBalance()-amount);
			System.out.println("Withdraw Success............................");
		}
		else {
			System.out.println("Overdraft Limit exceeded......");
		}
		
	}
	
		
	}
	
	


