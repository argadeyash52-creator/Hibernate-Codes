package com.controller;

import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EmployeeService service = new EmployeeService();

		while (true) {
			System.out.println("\n------ Employee CRUD Menu ------");
			System.out.println("1. Insert Employee");
			System.out.println("2. View Employee By ID");
			System.out.println("3. View All Employees");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Exit");
			System.out.print("Enter Choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			// -------- INSERT --------
			case 1:
				Employee emp = new Employee();

//				System.out.print("Enter Employee ID: ");
//				emp.setId(sc.nextInt());

				System.out.print("Enter Name: ");
				sc.nextLine(); // buffer clear
				emp.setName(sc.nextLine());

				System.out.print("Enter Salary: ");
				emp.setSalary(sc.nextDouble());

				service.insertData(emp);
				break;

			// -------- READ BY ID --------
			case 2:
				System.out.print("Enter Employee ID: ");
				int id = sc.nextInt();

				Employee e = service.getEmployeeById(id);
				if (e != null) {
					System.out.println(e.getId() + " " + e.getName() + " " + e.getSalary());
				} else {
					System.out.println("Employee Not Found");
				}
				break;

			// -------- READ ALL --------
			case 3:
				service.getAllEmployees()
						.forEach(x -> System.out.println(x.getId() + " " + x.getName() + " " + x.getSalary()));
				break;

			// -------- UPDATE --------
			case 4:
				System.out.print("Enter Employee ID to Update: ");
				int uid = sc.nextInt();

				Employee ue = service.getEmployeeById(uid);
				if (ue != null) {

					System.out.print("Enter New Name: ");
					sc.nextLine();
					ue.setName(sc.nextLine());

					System.out.print("Enter New Salary: ");
					ue.setSalary(sc.nextDouble());

					service.updateEmployee(ue);
					System.out.println("Employee Updated Successfully");
				} else {
					System.out.println("Employee Not Found");
				}
				break;

			// -------- DELETE --------
			case 5:
				System.out.print("Enter Employee ID to Delete: ");
				int did = sc.nextInt();

				Employee de = service.getEmployeeById(did);
				if (de != null) {
					service.deleteEmployee(de);
					System.out.println("Employee Deleted Successfully");
				} else {
					System.out.println("Employee Not Found");
				}
				break;

			case 6:
				System.out.println("Thank You!");
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid Choice");
			}
		}
	}
}
