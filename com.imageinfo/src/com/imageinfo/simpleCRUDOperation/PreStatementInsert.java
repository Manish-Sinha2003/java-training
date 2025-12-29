//package com.imageinfo.simpleCRUDOperation;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class PreStatementInsert {
//
//	public static void main(String[] args) {
//		Connection connection=new ConnectionController("driver").getConnection();
//		try {
//			connection.setAutoCommit(false);
//			//here we are using preparedStatement 
//			PreparedStatement preparedStatement=connection.prepareStatement("insert into BankAccount (Name,AccountType) values(?,?)");
//			
//			//we are setting the value
//			preparedStatement.setString(1,"Yahvi");
//			preparedStatement.setString(2,"Saving");
//			
//			preparedStatement.addBatch();
//			
//			preparedStatement.setString(1,"Priya");
//			preparedStatement.setString(2,"current");
//			
//			preparedStatement.addBatch();
//			
//			preparedStatement.setString(1,"rupesh");
//			preparedStatement.setString(2,"Saving");
//			
//			preparedStatement.addBatch();
//			
//			
//			int[] result=preparedStatement.executeBatch();
//			System.out.println(result);
//			
//			
//			//deleting....
//			
////			PreparedStatement preparedStatement2=connection.prepareStatement("delete from BankAccount where StudentId=?");
////			preparedStatement2.setInt(1,2);
////			
////			preparedStatement2.executeUpdate();
////			
////			connection.commit();
////			System.out.println("Insertion and Deletion successfull");
//			
//			//displaying
//			
////			ResultSet display=preparedStatement.executeQuery();
////			
////
////			while(display.next()) {
////				int id=display.getInt(1);
////				System.out.println(id);
////				System.out.println(display.getString(2));
////				System.out.println(display.getString(3));
////				
////			}
////			
//			connection.commit();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//	}
//
//}
