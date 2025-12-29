package com.imageinfo.management;

public class Transaction {
	private String method;
	private double amount;
	private String mode;
	public String getMethod() {
		return method;
	}
	
	public Transaction(String method, double amount, String mode) {
		super();
		this.method = method;
		this.amount = amount;
		this.mode = mode;
	}
	
	public double getAmount() {
		return amount;
	}
	public String getMode() {
		return mode;
	}
	@Override
	public String toString() {
		return "Transaction [method=" + method + ", amount=" + amount + ", mode=" + mode + "]";
	}
}
