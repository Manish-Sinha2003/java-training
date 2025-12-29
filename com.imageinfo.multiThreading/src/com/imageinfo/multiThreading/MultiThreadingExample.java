package com.imageinfo.multiThreading;

public class MultiThreadingExample {
    public static void main(String[] args) {
        
   
        BankAccount1 account = new BankAccount1("Manish", 5000);
        
    
        TransactionMethod atm1 = new TransactionMethod("ATM", account);
        TransactionMethod online = new TransactionMethod("Online", account);
        TransactionMethod upi = new TransactionMethod("UPI", account);
        TransactionMethod bankCounter = new TransactionMethod("BankCounter", account);


        Thread t1 = new Thread(() -> {
            atm1.withdraw(2000); 
        }, "ATM-1");

        Thread t2 = new Thread(() -> {
            online.deposit(1000);
        }, "ATM-2");

        Thread t3 = new Thread(() -> {
            upi.withdraw(1500);
        }, "ATM-3");

        Thread t4 = new Thread(() -> {
            bankCounter.deposit(2000);
        }, "ATM-4");

     
        t1.start();
        t2.start();
        t3.start();
        t4.start();

  
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

      
        System.out.println("------------------------------------------------");
        System.out.println("Final Balance in " + account.getName() + "'s account: ₹" + account.getBalance());
        System.out.println("------------------------------------------------");
    }
}
