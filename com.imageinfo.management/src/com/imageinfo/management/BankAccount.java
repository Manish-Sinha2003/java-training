package com.imageinfo.management;

import java.util.List;

public class BankAccount {
	private int tId;
	private String accType;
	private double balance;
	private Customer customer;
	private List<Transaction> transacton;
	public BankAccount(int tId, String accType, double balance, Customer customer, List<Transaction> transacton) {
		super();
		this.tId = tId;
		this.accType = accType;
		this.balance = balance;
		this.customer = customer;
		this.transacton = transacton;
	}
	public int gettId() {
		return tId;
	}
	public String getAccType() {
		return accType;
	}
	public double getBalance() {
		return balance;
	}
	public Customer getCustomer() {
		return customer;
	}
	public List<Transaction> getTransacton() {
		return transacton;
	}
	@Override
	public String toString() {
		return "BankAccount [tId=" + tId + ", accType=" + accType + ", balance=" + balance + ", customer=" + customer
				+ ", transacton=" + transacton + "]";
	}
	
	
}
