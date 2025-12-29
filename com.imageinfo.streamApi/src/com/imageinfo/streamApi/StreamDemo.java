package com.imageinfo.streamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee{
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public Employee(double salary) {
	
		this.salary = salary;
	}
	
	public Employee(int id) {
		super();
		this.id = id;
	}
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	
	
}

class Salary{
	private int salary;
	
	public Salary(int salary) {
		this.salary=salary;
	}
	
	public int getSalary() {
		return salary;
	}
}

public class StreamDemo {
	static void MapExample() { //map is use to convertion of data type
		Integer[] nums= {1,2,3};
		
		List<Employee> emp=Stream.of(nums)
				.map(StreamDemo::convertIdIntoObject).collect(Collectors.toList());
		
		System.out.println(emp);
		
	}
	
	static Employee convertIdIntoObject(Integer id) {
		return new Employee(id);
	}
	
	public static void main(String args[]) {
//		Employee[] employees= {
//				new Employee(1,"Manish",28000),null,new Employee(2,"Rahul",25000),null,new Employee(3,"Aman",35000)
//		};
//		
//		List<Employee> arrayToListsalaryFilter=Stream.of(employees)
//				.filter(emp->emp!=null).
//				filter(emp->emp.getSalary()>26000).collect(Collectors.toList());
//		
//		System.out.println(arrayToListsalaryFilter);
//		
//		MapExample();
		
//		List<Salary> salary=new ArrayList<>();
		Salary[] salary= {
				new Salary(30000),new Salary(30000),new Salary(30000),new Salary(30000)
		};
		

		
	}

}
