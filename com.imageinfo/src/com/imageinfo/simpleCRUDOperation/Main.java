//package com.imageinfo.simpleCRUDOperation;
//
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.util.Scanner;
//
//public class Main {
//	
//	public static void main(String[] args) throws SQLException {
//		 
//		Connection connection=new ConnectionController("driver").getConnection();
//		
//		Statement statement = connection.createStatement();
//		
//		Scanner sc=new Scanner(System.in);
////		PreparedStatement preparedStatement=connection.prepareStatement("insert int BankAccou(Name,AccountType) values(?,?)");
////		String sql = "INSERT INTO BankAccount (Name, AccountType) VALUES ( 'Aman', 'savingAcc')";
////		
////		int result=statement.executeUpdate(sql);
////		
////		System.out.println(result);
//		
////		preparedStatement.setString(1, "Krishan");
////		preparedStatement.setString(2, "ZeroAcc");
////		
////		int result=preparedStatement.executeUpdate();
//		
////		ResultSet display=preparedStatement.executeQuery("select* from BankAccount");
//		
//		System.out.println("Enter the Name: ");
//		String userGivenName=sc.next();
//		
//		System.out.println("Enter the Account Type: ");
//		String userGivenAccType=sc.next();
//		
//		String sql = "INSERT INTO BankAccount (Name, AccountType) VALUES ('" 
//	              + userGivenName + "', '" + userGivenAccType + "')";
//		System.out.println(sql);
//		int result=statement.executeUpdate(sql);
//		System.out.println("Effected row: "+result);
//		
//		ResultSet display=statement.executeQuery("select* from BankAccount");
//		
//		while(display.next()) {
//			int id=display.getInt(1);
//			System.out.println(id);
//			System.out.println(display.getString(2));
//			System.out.println(display.getString(3));
//			
//		}
//	}
//}
