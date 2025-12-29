package com.imageinfo.simpleCRUDOperation;

import java.sql.SQLException;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JoinRowSet;
import javax.sql.rowset.RowSetProvider;

public class CachedRowSetExample {
	private static final String url = "jdbc:mysql://localhost:3306/BankingSystem";
    private static final String user = "root";
    private static final String pass = "root123";
    
	public static void main(String[] args) throws SQLException {
		CachedRowSet bankSet=RowSetProvider.newFactory().createCachedRowSet();
		CachedRowSet balanceSet=RowSetProvider.newFactory().createCachedRowSet();
		JoinRowSet jrs=RowSetProvider.newFactory().createJoinRowSet();
		
		bankSet.setUrl(url);
		bankSet.setUsername(user);
		bankSet.setPassword(pass);
		
		bankSet.setCommand("select* from BankAccount");
		bankSet.execute();
		
		balanceSet.setUrl(url);
		balanceSet.setUsername(user);
		balanceSet.setPassword(pass);
		
		balanceSet.setCommand("select* from balance");
		balanceSet.execute();
		
		jrs.addRowSet(bankSet,"StudentId");
		jrs.addRowSet(balanceSet,"cust_id");
		jrs.moveToInsertRow();
		jrs.updateInt(1, 32);
		jrs.updateString(2, "Abc");
		jrs.updateString(3, "CurrentAcc");
		jrs.updateDouble(4, 23422.19);
		jrs.insertRow();
		
		while(jrs.next()) {
			System.out.println(jrs.getInt(1)+" , "+jrs.getString(2)+" , "+jrs.getString(3)+" , "+jrs.getDouble(4));
			
		}
		
		
	}
}
