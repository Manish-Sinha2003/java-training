package com.imageinfo.selfpractice;

class Box<T>{
	private T values;
	
	void set(T values) {
		this.values=values;
	}
	
	public T get() {
		return values;
	}
}

class ActiveCustomer<T extends Number>{
	private T id;
	
	void add(T id) {
		this.id=id;
	}
	
	public T get() {
		return id;
	}
	
}

public class GenericPractice {
	public static void main(String args[]) {
		
//		Box<Integer> box=new Box<>();
//		box.set(12);
//		box.set(11);
//		
//		System.out.println(box.get());
		
		ActiveCustomer<Integer> ac=new ActiveCustomer<>();
	}

}
