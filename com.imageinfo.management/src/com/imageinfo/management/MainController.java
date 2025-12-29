package com.imageinfo.management;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {
	public static List<Customer> findAccount(List<Customer> customers) {
		char store;
		List<Customer> cos=new ArrayList<>();
		for(Customer customer:customers) {
			store=customer.getAccount().charAt(customer.getAccount().length()-1);
			int temp=(int) store;
			
			if(temp%2==0) {
				cos.add(customer);
			}
		}
		return cos;
	}
    public static void main(String arg[]) {
        
        // 1. Create Customers
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Manish", "Badarpur","12345678901"));
        customers.add(new Customer(2, "Rahul", "Samaypur Badali","12345678902"));
        customers.add(new Customer(3, "Aman", "Delta, Greater Noida","12345678903"));
        customers.add(new Customer(4, "Krishan", "Noida Sec. 16","12345678904"));

        // 2. Create Transactions
        List<Transaction> txnList1 = Arrays.asList(
            new Transaction("Deposit", 5000, "Cash"),
            new Transaction("Withdrawal", 2000, "ATM"),
            new Transaction("Transfer", 1000, "UPI")
        );

        List<Transaction> txnList2 = Arrays.asList(
            new Transaction("Deposit", 8000, "Cheque"),
            new Transaction("Payment", 1500, "NetBanking")
        );

        // 3. Create Bank Accounts and link with Customers
        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount(101, "Savings", 12000.50, customers.get(0), txnList1));
        accounts.add(new BankAccount(102, "Current", 25000.00, customers.get(1), txnList2));
        accounts.add(new BankAccount(103, "Savings", 5000.00, customers.get(2),List.of(new Transaction("Withdrawal",5049,"Cheque"))));
        accounts.add(new BankAccount(104, "Salary", 30000.75, customers.get(3), new ArrayList<>()));

        // 4. Print All Accounts
        accounts.forEach(System.out::println);

      
        
        //5. Get transaction greater than 2000
        
        List<BankAccount> transaction=accounts.stream().filter(t->t.getTransacton().stream().anyMatch(s->s.getAmount()>6000)).toList();
        System.out.println("\n======================");
        
        transaction.forEach(System.out::println);
        
        //6. Balance filter
        
        List<BankAccount> balanceFilter=accounts.stream().filter(bal->bal.getBalance()>15000).toList();
        
        System.out.println("\n======================");
        
        balanceFilter.forEach(System.out::println);
        
        //7. Name Starts with A
        
        Optional<Customer> nameFilter=customers.stream().filter(cus->cus.getName().startsWith("A")).findFirst();
        
        System.out.println("\n======================");
        
        System.out.println(nameFilter);
        
        //8. Account no. ends with even digit
        
        List<Customer> accountEndsWithEven=findAccount(customers);
        
        System.out.println("\n======================");
        
        System.out.println(accountEndsWithEven);
        
        //9. partition customers into balance greater than 28000
        
        Map<Boolean,List<BankAccount>> balanceGrt20k=accounts.stream().collect(Collectors.partitioningBy(acc->acc.getBalance()>28000));
        
        System.out.println("\n balane Greater than 28k");
        
        balanceGrt20k.forEach((key,val)->val.forEach(data->System.out.println(key+":"+data)));
        
        //10. partition customer into group in that customer name start with A and Not A
        
        Map<Boolean,List<Customer>> nameStartWithAWithoutA=customers.stream().collect(Collectors.partitioningBy(cus->cus.getName().startsWith("A")));
        
        System.out.println("\n Name display of the customer By name");
        
//        System.out.println(nameStartWithAWithoutA);
        
        nameStartWithAWithoutA.forEach((key,val)->val.forEach(data->System.out.println(key+":"+data)));
        
        //11. partiton by deposit and withdrawal
       
        
        
        }
}
