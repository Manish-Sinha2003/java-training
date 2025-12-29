package com.imageinfo.bankDetails;

import java.util.ArrayList;
import java.util.List;


class Customer{
	private int id;
	private String name;
	private String accountType;
	private double balance;
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getAccountType() {
		return accountType;
	}
	public double getBalance() {
		return balance;
	}
	
	public Customer(int id, String name, String accountType, double balance) {
		super();
		this.id = id;
		this.name = name;
		this.accountType = accountType;
		this.balance=balance;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", accountType=" + accountType + ", balance=" + balance + "]";
	}
	
	
	
}

class Transaction{
	private int transactionId;
	
	private String transactionType;
	
	private double amount;
	
	private double balance;
	
	

	public Transaction(int transactionId, String transactionType, double amount, double balance) {
		super();
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.balance = balance;
	}
	
	
	public void setBalance(double amount,double balance) {
		
	}

	public int getTransactionId() {
		return transactionId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public double getBalance() {
		return balance;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", transactionType=" + transactionType + ", amount="
				+ amount + ", balance=" + balance + "]";
	}
	
	
}



public class StreamOperationBank {
	public static void main(String args[]) {
		
		List<Customer> customers=new ArrayList<>();
		
		customers.add(new Customer(1,"Manish","Saving Account",55000.00));
		customers.add(new Customer(2,"Rahul","Zero Balance Account",15000.00));
		customers.add(new Customer(3,"Aman","Saving Account",50000.90));
		customers.add(new Customer(4,"Krishan","Salary Account",24060.69));
		customers.add(new Customer(5,"Saurabh","Zero Balance Account",23450.54));
		customers.add(new Customer(6,"Gaurav","Saving Account",105043.32));
		customers.add(new Customer(7,"Deepika","Saving Account",150000.00));
		customers.add(new Customer(8,"Yahvi","Zero Account",50000.00));
		
		List<Transaction> transaction=new ArrayList<>();
		
		
		
	}
	
	


}
