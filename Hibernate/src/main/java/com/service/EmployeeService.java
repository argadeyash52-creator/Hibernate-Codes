package com.service;

import com.dao.EmployeeDao;
import com.entity.Employee;

import java.util.List;

public class EmployeeService {

	EmployeeDao dao = new EmployeeDao();

	// ================= INSERT =================
	public void insertData(Employee emp) {

	    if (emp.getSalary() > 0) {
	        dao.insertData(emp);
	    } else {
	        System.out.println("Invalid Salary");
	    }
	}

	// ================= GET BY ID =================
	public Employee getEmployeeById(int id) {
		return dao.getById(id);
	}

	// ================= GET ALL =================
	public List<Employee> getAllEmployees() {
		return dao.getAllData();
	}

	// ================= UPDATE =================
	public void updateEmployee(Employee emp) {
		dao.updateData(emp);
	}

	// ================= DELETE =================
	public void deleteEmployee(Employee emp) {
		dao.deleteData(emp);
	}
}
