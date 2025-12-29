
package com.imageinfo.employeeDetails;



import java.time.LocalDate;
import java.util.ArrayList;

import java.util.Collections;

import java.util.HashMap;

import java.util.List;

import java.util.Map;



/**

 * Represents an Employee with basic details such as id, name, department, and salary.

 */

class Employee {

    private int id;

    private String name;

    private String department;

    private double salary;
    
    private int age;
    
    private LocalDate joiningDate;
    
    private List<String> skills;



    /**

     * Constructor to initialize Employee object.

     * 

     * @param id         Employee ID

     * @param name       Employee Name

     * @param department Employee Department

     * @param salary     Employee Salary

     */

//    public Employee(int id, String name, String department, double salary) {
//
//        super();
//
//        this.id = id;
//
//        this.name = name;
//
//        this.department = department;
//
//        this.salary = salary;
//
//    }
    
    public Employee(int id, String name, String department, double salary, int age, LocalDate localDate,
    		List<String> skills) {
    	
    	super();
    	
    	this.id = id;
    	
    	this.name = name;
    	
    	this.department = department;
    	
    	this.salary = salary;
    	
    	this.age = age;
    	
    	this.joiningDate = localDate;
    	
    	this.skills = skills;
    }







	// Getters for Employee fields

//    public int getId() { return id; }
//
//
//	public String getName() { return name; }
//
//    public String getDepartment() { return department; }
//
//    public double getSalary() { return salary; }
//
    
    

//    @Override
//
//    public String toString() {
//
//        return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
//
//    }
//


	public int getId() {
		return id;
	}



	public String getName() {
		return name;
	}



	public String getDepartment() {
		return department;
	}



	public double getSalary() {
		return salary;
	}



	public int getAge() {
		return age;
	}



	public LocalDate getJoiningDate() {
		return joiningDate;
	}



	public List<String> getSkills() {
		return skills;
	}



	@Override
	public String toString() {
		
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + ", age="
				+ age + ", joiningDate=" + joiningDate + ", skills=" + skills + "]";
	}
	
	public static int arrangeInDescSalary(Employee emp1,Employee emp2) {
		return Double.compare(emp2.getSalary(),emp1.getSalary());
	}
	

}



/**

 * Main class to perform operations on Employee objects such as filtering, sorting, and grouping.

 */

public class EmployeeDetails {



    // Static variable to store total salary of all employees

    static double totalSalary = 0;



    /**

     * Generic method to print a list of any type.

     * 

     * @param <T>  Type of elements in the list

     * @param list List of elements to print

     */

    public static <T> void printGenericForm(List<T> list) {

        list.forEach(System.out::println);

    }



    public static void main(String[] arg) {



        // 1. Create a list of Employee objects

        List<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Manish", "Software Programmer Trainee", 28000.00,21,LocalDate.of(2025, 9, 11),List.of("java", "c++", "jdbc")));

        list.add(new Employee(2, "Rahul", "Software Programmer Trainee", 28000.00,25,LocalDate.of(2025, 9, 11),List.of("java", "flutter", "dart", "c++")));

        list.add(new Employee(3, "Krishan", "Software Programmer Trainee", 28000.00,27,LocalDate.of(2025, 9, 11),List.of("java","zk")));

        list.add(new Employee(4, "Aman", "Software Programmer", 28000.00,23,LocalDate.of(2025, 9, 11),List.of("java", "jdbc")));

        list.add(new Employee(5, "Gaurav", "Software Programmer", 33000.00,22,LocalDate.of(2025, 4, 14),List.of("java", "jdbc","c++","zk")));

        list.add(new Employee(6, "Deepika", "HR", 30000.00,22,LocalDate.of(2025, 4, 14),List.of("java", "excel","ppt")));

        list.add(new Employee(7, "Tarun", "SDE1", 80000.00,29,LocalDate.of(2020, 11, 02),List.of("java", "jdbc","c++","zk","hibernate","node")));

        list.add(new Employee(8, "Ashwani", "Team Lead", 35000.00,22,LocalDate.of(2025, 4, 14),List.of("java", "jdbc","c++","zk")));



        // 2. Filter employees with salary greater than 30000

//        List<Employee> filteredSalaryEmployee = new ArrayList<>();

//        list.forEach(emp -> {
//
//            if (emp.getSalary() > 30000) {
//
//                filteredSalaryEmployee.add(emp);
//
//            }
//
//        });
        List<Employee> filteredSalaryEmployee = list.stream().
        													filter(emp->emp.getSalary()>30000).
        														filter(emp->emp.getSkills().contains("zk"))
        															.toList();

        

        System.out.println("Employees with salary > 30000:");

        printGenericForm(filteredSalaryEmployee);



        // 3. Create a new list where employee names are in uppercase

     List<Employee> employeeNameUppercase = new ArrayList<>();

        list.forEach(emp -> employeeNameUppercase.add(

              new Employee(emp.getId(), emp.getName().toUpperCase(), emp.getDepartment(), emp.getSalary(), emp.getAge(), emp.getJoiningDate(), emp.getSkills())

     ));
        
      

        System.out.println("\nEmployees with uppercase names:");

        printGenericForm(employeeNameUppercase);



        // 4. Sort employees by their name (alphabetically)

        Collections.sort(list, (e1, e2) -> e1.getName().compareToIgnoreCase(e2.getName()));

        System.out.println("\nEmployees sorted by name:");

        printGenericForm(list);



        // 5. Calculate total salary of all employees

        list.forEach(emp -> totalSalary += emp.getSalary());

        System.out.println("\nTotal salary of all employees: " + totalSalary);



        // 6. Group employees by department

        Map<String, List<Employee>> departmentMap = new HashMap<>();

        list.forEach(emp -> 

            departmentMap.computeIfAbsent(emp.getDepartment(), k -> new ArrayList<>()).add(emp)

        );
        
        System.out.println("\nEmployees grouped by department:");

        System.out.println(departmentMap);
        
        // 7. filtering employee by age between 25-30
        
        List<Employee> filteredAge=new ArrayList<>();
        list.forEach(emp->{
        	if(emp.getAge()>25&&emp.getAge()<30)
        	filteredAge.add(emp);
        });
        
        printGenericForm(filteredAge);
        
        //8. filtering by skills Zk
        
        List<Employee> filteredSkills=new ArrayList<>();
        
        list.forEach(emp->{
        	if(emp.getSkills().contains("zk")) filteredSkills.add(emp);
        });
        
        System.out.println("\n Sort on the basis of skills");
        
        printGenericForm(filteredSkills);
        
        //9. sorting in decreasing order by salary
        
        Collections.sort(list,Employee::arrangeInDescSalary);
        
        System.out.println("\n Sort in desc salary");
        
        printGenericForm(list);
        
        //10. sort by oldest joining date
        
        System.out.println("\n sort by oldest joining date");
        
        Collections.sort(list,(emp1,emp2)-> emp1.getJoiningDate().compareTo(emp2.getJoiningDate()));
        
        printGenericForm(list);
        
        
        
        

    }

}

