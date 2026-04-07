package com.practice.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Component;

@Component
public class CustomResultSetExtractor implements ResultSetExtractor<Double> {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public double getAverageEmployeeSalary() {
		return jdbcTemplate.query("""
					select salary from employee
				""", this);
	}

	@Override
	public Double extractData(ResultSet rs) throws SQLException, DataAccessException {
		int count = 0;
		int sum = 0;

		while (rs.next()) {
			sum += rs.getDouble("salary");
			count++;
		}
		return (double) (sum / count);
	}

}
