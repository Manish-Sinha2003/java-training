package com.imageinfo.multiThreading;

public class TransactionMethod {
	private String modeType;
	private BankAccount1 account;
	
	public TransactionMethod(String modeType, BankAccount1 account) {
		super();
		this.modeType = modeType;
		this.account = account;
	}
	
	public void withdraw(double amount) {
		account.withdraw(amount,this);
	}
	
	public void deposit(double amount) {
		account.deposit(amount,this);
	}
	
	
}
