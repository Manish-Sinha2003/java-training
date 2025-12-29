package com.imageinfo.management;

public class Customer {
	private int id;
	private String name;
	private String address;
	private String accountNo;
	public Customer(int id, String name, String address,String accountNo) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.accountNo=accountNo;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getAddress() {
		return address;
	}
	public String getAccount() {
		return accountNo;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", address=" + address + ", accountNo= "+accountNo + "]";
	}
	
	
}
