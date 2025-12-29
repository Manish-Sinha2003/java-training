package com.imageinfo.streamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee2{
	private String name;
	private String city;
	
	public Employee2(String name, String city) {
		super();
		this.name = name;
		this.city = city;
	}
	public String getName() {
		return name;
	}
	public String getCity() {
		return city;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", city=" + city + "]";
	}
	
	
	
}

public class AdvStream {
	public static void main(String[] args) {
		List<Employee2> employees=new ArrayList<>();
		
		employees.add(new Employee2("Manish","Delhi"));
		employees.add(new Employee2("Rupesh","Gurugram"));
		employees.add(new Employee2("Saurabh","Delhi"));
		employees.add(new Employee2("Gaurav","GN"));
		employees.add(new Employee2("Aman","Benglore"));
		employees.add(new Employee2("Krishan","GN"));
		employees.add(new Employee2("Rahul","Delhi"));
		employees.add(new Employee2("Ritesh","Benglore"));
		
		Map<String,List<Employee2>> groupByLoc=employees.stream().collect(Collectors.groupingBy(emp->emp.getCity()));
		
		System.out.println("Printing Loc without shorthand");
		
		for(String key:groupByLoc.keySet()) {
			List<Employee2> temp=groupByLoc.get(key);
			temp.forEach(data->System.out.println(key+ ":" + data));
			System.out.println("-------------------------");
		}
		
		System.out.println("\nPrinting Loc with shorthand");
		
		groupByLoc.forEach((key,val)->val.forEach(data->System.out.println(key+":"+data)));
		
		ArrayList<String> data=new ArrayList<>();

		for(int i=0;i<=1000000;i++) {
			data.add("Data"+i);
		}
		
		long startTime=System.currentTimeMillis();
		data.stream().forEach(d->d.toLowerCase().toUpperCase().toLowerCase());
		long endTime=System.currentTimeMillis();
		
		System.out.println("Total Time: "+(endTime-startTime));
		
		startTime=System.currentTimeMillis();
		data.parallelStream().forEach(d->d.toLowerCase().toUpperCase().toLowerCase());
		endTime=System.currentTimeMillis();
		
		System.out.println("Total Time: "+(endTime-startTime));
		
	}

}
