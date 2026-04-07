package com.practice.service;

import java.sql.Date;

import org.springframework.stereotype.Service;

import com.practice.AppConfig;
import com.practice.dao.CustomResultSetExtractor;
import com.practice.dao.CustomRowCallBackHandler;
import com.practice.dao.EmployeeDao;
import com.practice.datasource.Employee;

@Service
public class EmployeeService {

	private final EmployeeDao employeeDao;
	private final CustomRowCallBackHandler customRowCallBackHandler;
	private final CustomResultSetExtractor customResultSetExtractor;

	public EmployeeService(EmployeeDao employeeDao, CustomRowCallBackHandler customRowCallBackHandler,
			CustomResultSetExtractor customResultSetExtractor) {
		super();
		this.employeeDao = employeeDao;
		this.customRowCallBackHandler = customRowCallBackHandler;
		this.customResultSetExtractor = customResultSetExtractor;
	}

	public void doAction() {
		System.out.println("List all employees' emails :: ");
		employeeDao.listEmployeeEmails().forEach(System.out::println);

		System.out.println("List all employees :: " + employeeDao.listAllEmployees());

		System.out.println("Find employee by email :: " + employeeDao.findEmployeeByEmail("johnsmith@gmail.com"));

		System.out.println("Find employee by id :: " + employeeDao.findEmployeeById(0));

		System.out.println("Find employee by email v2 :: " + employeeDao.findEmployeeByEmailV2("johnsmith@gmail.com"));

		System.out.println("Find employee by first name and last name :: "
				+ employeeDao.findEmployeeByFirstNameAndLastName("John", "Smith"));

		employeeDao.createEmployee(
				new Employee(null, "Hnin", "Phyu", "hnin@gmail.com", "888-888-888", Date.valueOf("2025-03-03"), 6000));
		System.out.println("List all employees :: " + employeeDao.listAllEmployees());

		employeeDao.updateSalary(0, 3500);
		System.out.println("Updated salary :: " + employeeDao.findEmployeeById(0));

		employeeDao.deleteEmployee(0);
		System.out.println("List all employees :: " + employeeDao.listAllEmployees());

		System.out.println("Find average salary using RollCallBackHandler :: "
				+ customRowCallBackHandler.getAverageEmployeeSalary());

		System.out.println("Find average salary using native way :: " + employeeDao.getAverageSalaryWithNativeWay());

		System.out.println("Find average salary using ResultSetExtractor :: "
				+ customResultSetExtractor.getAverageEmployeeSalary());
	}

}
