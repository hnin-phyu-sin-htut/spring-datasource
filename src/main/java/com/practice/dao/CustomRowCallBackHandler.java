package com.practice.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomRowCallBackHandler implements RowCallbackHandler {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private int count;
	private double sum;

	public double getAverageEmployeeSalary() {
		jdbcTemplate.query("""
					select salary from employee
				""", this);
		return this.getAverage();
	}

	@Override
	public void processRow(ResultSet rs) throws SQLException {
		sum += rs.getDouble("salary");
		count++;
	}

	public double getAverage() {
		return sum / count;
	}

}
