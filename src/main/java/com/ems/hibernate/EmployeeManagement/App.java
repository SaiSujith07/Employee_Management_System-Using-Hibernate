package com.ems.hibernate.EmployeeManagement;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class App {
	static SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	static Session session = null;
	static Transaction transaction = null;
	static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
    	
    	Runtime.getRuntime().addShutdownHook(new Thread(() -> sessionFactory.close()));
        
    	System.out.println("------EMPLOYEE MANAGEMENT SYSTEM------");
    	while (true) {
    		System.out.println("Press-1 -----> READ EMPLOYEE");
    		System.out.println("Press-2 -----> ADD EMPLOYEE");
    		System.out.println("Press-3 -----> UPDATE EMPLOYEE");
    		System.out.println("Press-4 -----> DELETE EMPLOYEE");
    		System.out.println("Press any other number to stop");
    		
    		System.out.print("Enter your choice: ");
    		int choice = scanner.nextInt();
    		
    		switch (choice) {
    		case 1:
    			readEmployee();
    			break;
    		case 2:
    			addEmployee();
    			break;
    		case 3:
    			updateEmployee();
    			break;
    		case 4:
    			deleteEmployee();
    			break;
			
			default:
				System.out.println("THANK YOU FOR USING OUR EMPLOYEE MANAGEMENT SYSTEM...");
				System.out.println("Have a Nice Day!");
				System.exit(0);
			}
    	}
    	
    }
    
    public static void readEmployee() {
    	System.out.print("Enter the Employee ID: ");
    	int id = scanner.nextInt();
    	
    	session = sessionFactory.openSession();
    	Employee employee = session.get(Employee.class, id);
    	
    	if (employee != null) {
    		System.out.println("Employee Details Found!");
    		System.out.println("Employee Name: " + employee.getName());
    		System.out.println("Employee Email: " + employee.getEmail());
    		System.out.println("Employee Salary: " + employee.getSalary());
    		System.out.println("Employee PhoneNumber: " + employee.getPhone());
    		System.out.println("Employee Type: " + employee.getType());
    	} else {
    		System.out.println("Employee with ID " + id + " doesn't exist");
    	}
    	
    	session.close();
    }
    
    public static void addEmployee() {
    	System.out.println("Enter the Employee Details below: ");
    	System.out.print("Enter the Employee name: ");
    	String name = scanner.next();
    	System.out.print("Enter the Employee Email: ");
    	String email = scanner.next();
    	System.out.print("Enter the employee Phone: ");
    	String phone = scanner.next();
    	System.out.print("Enter the Employee Type (FULL_TIME / PART_TIME): ");
        String typeInput = scanner.next().toUpperCase(); // Convert to uppercase to match enum constants

        Employee.Type type;
        try {
            type = Employee.Type.valueOf(typeInput);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid type entered. Defaulting to PART_TIME.");
            type = Employee.Type.PART_TIME;
        } 
        System.out.print("Enter Employee Salary: ");
        double salary = scanner.nextDouble();
        
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        
        Employee employee = new Employee();
        employee.setName(name);
        employee.setEmail(email);
        employee.setPhone(phone);
        employee.setSalary(salary);
        employee.setType(type);
        
        session.persist(employee);
        
        System.out.println("Employee Added Successfully!");
        
        transaction.commit();
        session.close();
    }
    
    public static void updateEmployee() {
        System.out.print("Enter the Employee ID: ");
        int id = scanner.nextInt();

        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        Employee employee = session.get(Employee.class, id);

        if (employee == null) {
            System.out.println("Employee with ID " + id + " doesn't exist!");
            session.close();
            return;
        }

        boolean continueUpdating = true;
        while (continueUpdating) {
            System.out.println("\nPress-1 ---> Change Name");
            System.out.println("Press-2 ---> Change Email");
            System.out.println("Press-3 ---> Change Phone");
            System.out.println("Press-4 ---> Change Salary");
            System.out.println("Press-5 ---> Change Type");
            System.out.println("Press-0 ---> Save and Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the New Name: ");
                    employee.setName(scanner.next());
                    break;

                case 2:
                    System.out.print("Enter the New Email: ");
                    employee.setEmail(scanner.next());
                    break;

                case 3:
                    System.out.print("Enter the New Phone: ");
                    employee.setPhone(scanner.next());
                    break;

                case 4:
                    System.out.print("Enter the New Salary: ");
                    employee.setSalary(scanner.nextDouble());
                    break;

                case 5:
                    System.out.print("Enter the New Type (FULL_TIME / PART_TIME): ");
                    String typeInput = scanner.next().toUpperCase();
                    try {
                        Employee.Type newType = Employee.Type.valueOf(typeInput);
                        employee.setType(newType);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid type entered. No changes made to employee type.");
                    }
                    break;

                case 0:
                    continueUpdating = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        session.update(employee);
        transaction.commit();
        session.close();
        System.out.println("Employee details updated successfully!");
    }
    
    public static void deleteEmployee() {
    	System.out.print("Enter the Employee ID: ");
    	int id = scanner.nextInt();
    	
    	session = sessionFactory.openSession();
    	transaction = session.beginTransaction();
    	
    	Employee employee = session.get(Employee.class, id);
    	
    	if (employee != null) {
    		session.remove(employee);
    		System.out.println("Employee with ID " + id + " removed Successfully!");
    	} else {
    		System.out.println("Employee with ID-" + id + " doesn't exist");
    	}
    	
    	transaction.commit();
    	session.close();
    }

}
