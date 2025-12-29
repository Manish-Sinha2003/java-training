//package com.imageinfo.simpleCRUDOperation;
//
//import java.io.FileReader;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.Reader;
//import java.sql.SQLException;
//
//import javax.sql.rowset.RowSetProvider;
//import javax.sql.rowset.WebRowSet;
//
//public class WebRowSetExample {
//	private static final String url = "jdbc:mysql://localhost:3306/BankingSystem";
//    private static final String user = "root";
//    private static final String pass = "root123";
//    
//    private static WebRowSet webRowSet;
//    
//	public static void main(String args[]) throws SQLException, IOException {
//		webRowSet=RowSetProvider.newFactory().createWebRowSet();
//		
//		webRowSet.setUrl(url);
//		webRowSet.setUsername(user);
//		webRowSet.setPassword(pass);
//		
//		webRowSet.setCommand("select* from BankAccount");
////		webRowSet.execute();
//		readXml();
//		
//		
//		while(webRowSet.next()) {
//			System.out.println(webRowSet.getInt(1)+" | "+webRowSet.getString(2)+" | "+webRowSet.getString(3));
//		}
////		writeXml();
//		
//	}
//	
//	static void writeXml() throws IOException, SQLException {
//		FileWriter writer=new FileWriter("./BankDetail.xml");
//		webRowSet.writeXml(writer);
//	}
//	
//	static void readXml() throws IOException, SQLException {
//		Reader reader=new FileReader("./BankDetail.xml");
//		webRowSet.readXml(reader);
//	}
//}
