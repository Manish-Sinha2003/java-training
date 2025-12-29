package com.iispl.staff;

import java.util.ArrayList;

public class MethodRefrenceDemo {
	
	static void sum(int x) {
		System.out.println("Sum : "+ x);
	}

	public static void main(String[] args) {
		ArrayList<Integer> arr=new ArrayList<>();
		arr.add(10);
		arr.add(20);
		arr.add(30);
		
		arr.forEach(MethodRefrenceDemo::sum);

	}

}
