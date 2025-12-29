package com.imageinfo.multiThreading;

public class BankAccount1 {
	private String name;
	private double balance=1000;
	
	public BankAccount1(String name,double balance) {
		super();
		this.name = name;
		this.balance=balance;
	}
	
	public void deposit(double amount,TransactionMethod transaction) {
		System.out.println("Deposting....");
		try {
			synchronized(this) {
				Thread.sleep(1000);
				balance+=amount;
				System.out.println("Customer Deposisted "+amount+ " using "+ Thread.currentThread().getName()+" mode and balance amount "+balance);
			}
		}catch(Exception e) {
			
		}
		
	}
	
	public synchronized void withdraw(double amount,TransactionMethod transaction) {
		if(balance>=amount) {
			System.out.println(Thread.currentThread().getName()+" is going to wihdraw");
			try {
				synchronized(this) {
					Thread.sleep(2000);
					balance-=amount;
					System.out.println("You withdraw "+amount+" using "+ Thread.currentThread().getName());
				}
			}catch(Exception e) {
				
			}

		}
		else {
			System.out.println("Insufficient Amount!!!!");
		}
	}
	
	public double getBalance() {
		return balance;
	}
	
	public String getName() {
		return name;
	}
}
