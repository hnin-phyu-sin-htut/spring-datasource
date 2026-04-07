package com.practice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

import com.practice.datasource.Employee;

@Repository
public class EmployeeDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public double getAverageSalaryWithNativeWay() {
		return jdbcTemplate.queryForObject("""
					select avg(salary) from employee
				""", Double.class);
	}

	public void deleteEmployee(int id) {
		jdbcTemplate.update("""
					delete from employee where id = ?
				""", id);
	}

	public void updateSalary(int id, double salary) {
		jdbcTemplate.update("""
					update employee set salary = ? where id = ?
				""", salary, id);
	}

	public void createEmployee(Employee employee) {
		jdbcTemplate.update("""
					insert into employee(first_name, last_name, email, phone_number, hired_date, salary) values
					(?, ?, ?, ?, ?, ?)
				""", employee.firstName(), employee.lastName(), employee.email(), employee.phoneNumber(),
				employee.hiredDate(), employee.salary());
	}

	public Employee findEmployeeByFirstNameAndLastName(String firstName, String lastName) {
		return jdbcTemplate.queryForObject("""
					select * from employee where first_name = ? and last_name = ?
				""", this::mapToEmployee, firstName, lastName);
	}

	public Employee findEmployeeById(int id) {
		return jdbcTemplate.queryForObject("""
					select * from employee where id = ?
				""", this::mapToEmployee, id);
	}

	public Employee findEmployeeByEmailV2(String email) {
		return jdbcTemplate.query(new PreparedStatementCreator() {

			@Override
			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
				return con.prepareStatement("""
							select * from employee where email = ?
						""");
			}
		}, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, email);
			}
		}, new ResultSetExtractor<Employee>() {

			@Override
			public Employee extractData(ResultSet rs) throws SQLException, DataAccessException {
				while (rs.next()) {
					return new Employee(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"),
							rs.getString("email"), rs.getString("phone_number"), rs.getDate("hired_date"),
							rs.getDouble("salary"));
				}
				return null;
			}
		});
	}

	public Employee findEmployeeByEmail(String email) {
		return jdbcTemplate.queryForObject("""
					select * from employee where email = ?
				""", this::mapToEmployee, email);
	}

	public List<Employee> listAllEmployees() {
		return jdbcTemplate.query("""
					select * from employee
				""", this::mapToEmployee);
	}

	private Employee mapToEmployee(ResultSet rs, int i) {
		try {
			return new Employee(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"),
					rs.getString("email"), rs.getString("phone_number"), rs.getDate("hired_date"),
					rs.getDouble("salary"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<String> listEmployeeEmails() {
		return jdbcTemplate.queryForList("""
					select email from employee
				""", String.class);
	}

}
