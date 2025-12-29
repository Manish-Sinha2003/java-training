package com.imageinfo.multiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Printer{
	public void print() {
		System.out.println("Printing....");
		
	}
	
	public void scan() {
		System.out.println("Scanning.....");
	}
}
public class MtExample {
	public static void main(String args[]) {
		ExecutorService executorService= Executors.newFixedThreadPool(5);
		
		Printer epson =new Printer();
		Runnable r=()->{
			epson.print();
		};
		
		Runnable r1=()->{
			epson.scan();
		};
		
		for(int i=1;i<=10;i++) {
			executorService.submit(r);
		}
		
		for(int i=1;i<=10;i++) {
			executorService.submit(r1);
		}
		
		executorService.shutdown();
	}
}
