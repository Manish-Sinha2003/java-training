package com.imageinfo.multiThreading;

class BankAccount{
	private int balance=1000;
	
	public synchronized void deposit(int amount) {
		balance+=amount;
		System.out.println("Customer Deposisted "+amount+ " using "+ Thread.currentThread().getName()+" mode and balance amount "+balance);
	}
	
	public synchronized void withdraw(int amount) {
		if(balance>=amount) {
			System.out.println(Thread.currentThread().getName()+" is going to wihdraw");
			balance-=amount;
			System.out.println("You withdraw "+amount+" using "+ Thread.currentThread().getName());
		}
		else {
			System.out.println("Insufficient Amount!!!!");
		}
	}
	
	public int getBalance() {
		return balance;
	}
}

public class SynchronizedExamplePractice{
	public static void main(String args[]) throws InterruptedException {
		BankAccount account=new BankAccount();
		
		Thread t1=new Thread(()->account.deposit(1000),"UPI");
		
		Thread t2=new Thread(()->account.withdraw(1500),"ATM");
		
		
		Thread t3=new Thread(()->account.withdraw(600),"UPI");
		
		Thread t4=new Thread(()->account.deposit(1500),"Bank Counter");
		
		
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
		t1.join();
		t4.join();
		t2.join();
		t3.join();
		
		System.out.println(account.getBalance());
		
	}

}

