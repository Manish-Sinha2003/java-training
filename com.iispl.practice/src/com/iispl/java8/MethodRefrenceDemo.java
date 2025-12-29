package com.iispl.java8;

import java.util.function.*;

@FunctionalInterface
interface Calculator{
	 String sqt(int x);
}

public class MethodRefrenceDemo {
	public static void main(String[] args) {
		
		Function<Integer,String> operator = MethodRefrenceDemo::printSqt;
		System.out.println(operator.apply(45));
		
		System.out.println("=======================================");
		
		Calculator c =MethodRefrenceDemo::printSqt;;
		System.out.println(""+c.sqt(20));
	}
	

	public static String printSqt(int x) {
		return ("The Sqt of "+ x +" is: "+x*x);	}


}
