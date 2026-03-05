package com.codegnan.javaapp05032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.codegnan.javaapp05032026.entity.Employee;

public class MainProgram {
	public static void main(String[] args) {
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");
		
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306", username, password);
			dbStmt = dbConn.createStatement();
			
			String sql1 = "USE cdg_hyd_jfs_050";
			
			dbStmt.executeUpdate(sql1);
			
			String sql2 = "SELECT * FROM employee_information";
			
			dbResultSet = dbStmt.executeQuery(sql2);
			
			ArrayList<Employee> employeeList = new ArrayList<Employee>();
			
			while (dbResultSet.next()) {
				Employee employee = new Employee();
				
				employee.setEmployeeId(dbResultSet.getInt("employee_Id"));
				employee.setFirstName(dbResultSet.getString("first_name"));
				employee.setLastName(dbResultSet.getString("last_name"));
				employee.setDateOfJoining(dbResultSet.getString("date_of_joining"));
				employee.setEmailAddress(dbResultSet.getString("email_address"));
				employee.setMobileNumber(dbResultSet.getString("mobile_number"));
				
				employeeList.add(employee);
			}
			
			for(Employee emp: employeeList) {
				System.out.println(emp);
				System.out.println();
			}
			
			/*while(dbResultSet.next()) {
			Employee employee = new Employee();
			employee.setEmployeeId(dbResultSet.getInt("employee_id"));
			employee.setFirstName(dbResultSet.getString("first_name"));
			employee.setLastName(dbResultSet.getString("last_name"));
			employee.setDateOfJoining(dbResultSet.getString("date_of_joining"));
			employee.setEmailAddress(dbResultSet.getString("email_address"));
			employee.setMobileNumber(dbResultSet.getString("mobile_number"));
			
			System.out.println(employee);
			System.out.println();
			}*/
		
			/*if(dbResultSet.next()) {
			System.out.println("Employee found. Here are the details:");
			
			Employee employee = new Employee();
			employee.setEmployeeId(dbResultSet.getInt("employee_id"));
			employee.setFirstName(dbResultSet.getString("first_name"));
			employee.setLastName(dbResultSet.getString("last_name"));
			employee.setDateOfJoining(dbResultSet.getString("date_of_joining"));
			employee.setEmailAddress(dbResultSet.getString("email_address"));
			employee.setMobileNumber(dbResultSet.getString("mobile_number"));
			
			System.out.println(employee);*/
			
			/*ArrayList employeeData = new ArrayList();
			employeeData.add(dbResultSet.getInt("employee_id"));
			employeeData.add(dbResultSet.getString("first_name"));
			employeeData.add(dbResultSet.getString("last_name"));
			employeeData.add(dbResultSet.getString("date_of_joining"));
			employeeData.add(dbResultSet.getString("email_address"));
			employeeData.add(dbResultSet.getString("mobile_number"));
			
			for (Object data : employeeData) {
				System.out.println(data);
			}*/
			
			/*String[] employeeData = {
					dbResultSet.getString("employee_id"),
					dbResultSet.getString("first_name"),
					dbResultSet.getString("last_name"),
					dbResultSet.getString("date_of_joining"),
					dbResultSet.getString("email_address"),
					dbResultSet.getString("mobile_number")
			};
			
			for (String data : employeeData) {
				System.out.println(data);
			}*/
			
			/*int employeeId = dbResultSet.getInt("employee_id");
			String firstName = dbResultSet.getString("first_name");
			String lastName = dbResultSet.getString("last_name");
			String dateOfJoining = dbResultSet.getString("date_of_joining");
			String emailAddress = dbResultSet.getString("email_address");
			String mobileNumber = dbResultSet.getString("mobile_number");*/
			/*
			} else {
			System.out.println("Employee not found with the given employee id.");
			}*/
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}
		
		try {
			if(dbResultSet != null) {
				dbResultSet.close();
			}
			
			if(dbStmt != null) {
				dbStmt.close();
			}
			
			if(dbConn != null) {
				dbConn.close();
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
	}
}
