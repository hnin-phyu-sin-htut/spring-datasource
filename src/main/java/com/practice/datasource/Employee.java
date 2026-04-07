package com.practice.datasource;

import java.sql.Date;

/*
 * record class (read-only)
 * ==========================
 * => best for storing data
 * => immutable by default (no setter method)
 * => data > logic
 */
public record Employee(
			Integer id,
			String firstName,
			String lastName,
			String email,
			String phoneNumber,
			Date hiredDate,
			double salary
		) {

}
