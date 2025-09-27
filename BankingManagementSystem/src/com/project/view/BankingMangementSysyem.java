package com.project.view;

import java.util.Scanner;

import com.project.service.BankingService;

public class BankingMangementSysyem {

	public static void main(String[] args) {
	
		Scanner scanner=new Scanner(System.in);
		BankingService service = new BankingService();
		while(true) {
		System.out.println("*************************************************************");
		System.out.println("*************************************************************");
		System.out.println("******************Welcome to *******************************");
		System.out.println("************Banking Mangement Sysyem************************");
		System.out.println("***********************************************************");
		System.out.println("***********************************************************");
		System.out.println("******************1.Add Customer***************************");
		System.out.println("******************2.Add Account***************************");
		System.out.println("******************3.Deposit Amount***************************");
		System.out.println("******************4.Withdraw Amount************************");
		System.out.println("******************5.Check Balance**************************");
		System.out.println("******************6.View Accounts***************************");
		System.out.println("***********************************************************");
		System.out.println("***********************************************************");

	    int choice=scanner.nextInt();
	    switch(choice) {
	    case 1:
	    	System.out.println("Enter Customer id:");
	    	String id=scanner.next();
	    	System.out.println("Enter Customer name:");
	    	String name=scanner.next();
	    	service.createCustomer(id,name);
	    	break;
	    case 2:
	    	System.out.println("Enter Account Type:");
	    	String acc_type=scanner.next();
	    	System.out.println("Enter Account Number:");
	    	String acc_number=scanner.next();
	    	System.out.println("Enter Customer id:");
	    	String cus_id=scanner.next();
	    	System.out.println("Enter Initial Deposit:");
	    	double initial_deposit=scanner.nextDouble();
	    	service.createAccount(acc_type,acc_number,cus_id,initial_deposit);
	    	break;
	    case 3:
	    	System.out.println("Enter account number:");
	    	String dep_acc_num=scanner.next();
	    	System.out.println("Enter amount:");
	    	String dep_amount=scanner.next();
	    	service.deposit(dep_acc_num,dep_amount);
	    	break;
	    case 4:
	    	System.out.println("Enter account number:");
	    	String withdraw_acc_num=scanner.next();
	    	System.out.println("Enter amount:");
	    	double withdraw_amount=scanner.nextDouble();
	    	service.withdraw(withdraw_acc_num,withdraw_amount);
	    	break;
	    case 5:
	    	System.out.println("Enter account number:");
	    	String check_acc_num=scanner.next();
	    	service.checkBalance(check_acc_num);
	    	break;
	    case 6:
	    	service.getAccounts();
	    	break;
	  
	    default:
	    	System.out.println("Hello karimunnisa please enter valid choice");
	    	break;
	    }
	}
	}
}
