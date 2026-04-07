package com.practice;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.practice.service.EmployeeService;

public class Main {
	/*
	 * RowMapper
	 * ==========
	 * => return object/list
	 * => stateless
	 * => no manual looping (Spring handles it)
	 * 
	 * RowCallBackHandler
	 * ===================
	 * => no return
	 * => stateful (memory save by developer)
	 * => no manual looping
	 * 
	 * ResultSetExtractor
	 * ===================
	 * => return anything
	 * => manual looping required
	 * => use for complex logic
	 */

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		context.registerShutdownHook();

		EmployeeService employeeService = context.getBean(EmployeeService.class);
		employeeService.doAction();

	}

}
