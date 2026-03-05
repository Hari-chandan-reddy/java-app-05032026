package com.codegnan.javaapp05032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class MainProgram2 {
	public static void main(String[] args) {
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");
		
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbResultSet =	null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", username, password);
			dbStmt = dbConn.createStatement();
			
			//String sql = "SELECT mobile_number FROM employee_information";
			String sql = "SELECT employee_id, mobile_number FROM employee_information";
			
			dbResultSet = dbStmt.executeQuery(sql);
			
			HashMap<Integer, String> mobileNumbersMap = new HashMap<Integer, String>();
			
			while(dbResultSet.next()) {
				mobileNumbersMap.put(dbResultSet.getInt("employee_id"), dbResultSet.getString("mobile_number"));
			}
			
			//System.out.println(mobileNumbersMap);
			
			Set<Entry<Integer, String>> mapEntries =  mobileNumbersMap.entrySet();
			HashSet<Entry> entriesSet = new HashSet<Entry>(mapEntries); 
			for (Entry entry: entriesSet) {
				int employeeId = (Integer) entry.getKey();
				String mobileNumber = (String) entry.getValue();
				
				System.out.println("Employee ID: " + employeeId);
				System.out.println("Mobile Number: " + mobileNumber);
				System.out.println();
			}
			
			/*String[][] mobileNumbers = new String[8][2];
					
			int counter = 0;
			
			while(dbResultSet.next()) {
				mobileNumbers[counter][0] = dbResultSet.getString("employee_id");
				mobileNumbers[counter][1] = dbResultSet.getString("mobile_number");
				
				counter++;
			}
			
			for (int x = 0; x < mobileNumbers.length; x++) {
				System.out.println(mobileNumbers[x][0]);
				System.out.println(mobileNumbers[x][1]);
			}*/
			
			/*ArrayList<String> mobileNumbersList = new ArrayList<String>();
			
			while(dbResultSet.next()) {
				mobileNumbersList.add(dbResultSet.getString("employee_id"));
				mobileNumbersList.add(dbResultSet.getString("mobile_number"));
			}
			
			System.out.println(mobileNumbersList);*/
			
			/*ArrayList<Integer> employeeIdsList = new ArrayList<Integer>();
			ArrayList<String> mobileNumbersList = new ArrayList<String>();
			
			while(dbResultSet.next()) {
				employeeIdsList.add(dbResultSet.getInt("employee_id"));
				mobileNumbersList.add(dbResultSet.getString("mobile_number"));
			}
			
			System.out.println(employeeIdsList);
			System.out.println(mobileNumbersList);*/
			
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
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbResultSet != null) {
					dbResultSet.close();					
				}
				
				if (dbStmt != null) {
					dbStmt.close();					
				}
				
				if (dbConn != null) {
					dbConn.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}
}