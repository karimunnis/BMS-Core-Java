package com.project.service;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import com.project.model.Account;
import com.project.model.CurrentAccount;
import com.project.model.Customer;
import com.project.model.SavingsAccount;
public class BankingService {
	private Map<String, Customer> customers=new LinkedHashMap<>();
	private Map<String, Account> accounts=new LinkedHashMap<>();
	public void createCustomer(String id, String name) {
		if(!Customers.containskey(id)) {
			
		
		
			System.out.println("Customer id already exists");
			
		}
		else {
			Customer customer = new Customer(id,name);
			Customers.put(id,customer);
			System.out.println("Customer added Successfully........................");
		}
	}
	public void createAccount(String acc_type, String acc_number, String cus_id, double initial_deposit) {
		if(customers.containsKey(cus_id)){
			if(accounts.containsKey(acc_type)) {
				System.out.println("Account number already exist........ ");
			}
			else
			{
				if(acc_type.equalsIgnoreCase("savings")) {
					Customer customer=customers.get(cus_id);
					Account account=new SavingsAccount(acc_number,customer,initial_deposit);
					accounts.put(acc_number,account);
				}
				else if(acc_type.equals("current")){
					Customer customer=customers.get(cus_id);
					Account account=new CurrentAccount(acc_number,customer,initial_deposit);
					accounts.put(acc_number,account);
					
				}
				else {
					System.out.println("Invalid account type......");
				}
			}
		}
		else {
			System.out.println("Invalid customer id............");
		}
	}
	public void deposit(String dep_acc_num, String dep_amount) {
		if(accounts.containsKey(dep_acc_num)) {
			Account account=accounts.get(dep_acc_num);
			account.deposit(dep_amount);  
		}
		else {
			System.out.println("Invalid account number......");
		}
		
	}
	public void withdraw(String withdraw_acc_num, double withdraw_amount) {
		if(accounts.containsKey(withdraw_acc_num)) {
			Account account=accounts.get(withdraw_acc_num);
			account.withdraw(withdraw_amount);  
		}
		else {
			System.out.println("Invalid account number......");
		}
		
	}
		

	public void checkBalance(String check_acc_num) {
		if(accounts.containsKey(check_acc_num)) {
			Account account=accounts.get(check_acc_num);
			double balance= account.getBalance();  
		}
		else {
			System.out.println("Invalid accont number......");
		}
		
	}
	public void getAccounts() {
		Collection<Account> accList=accounts.values();
		for(Account obj:accList) {
			System.out.println(obj);
		}
		
	
		
	}
	
		
	}
	

