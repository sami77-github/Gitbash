package com.tekpyramid.vtiger.databaseutility;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;
import com.tekpyramid.vtiger.fileutility.PropertiesUtility;

public class DatabaseUtility {

	// To connect to Database
	Connection conn = null;
	public void getConnectToDataBase() throws IOException, SQLException {
	try {
		PropertiesUtility pu = new PropertiesUtility();
		String url = pu.getDatafromProperties("dburl");
		String username = pu.getDatafromProperties("dbusername");
	 	String password = pu.getDatafromProperties("dbpassword");
	 	
	 	Driver driver = new Driver();
	 	DriverManager.registerDriver(driver);
	 	conn = DriverManager.getConnection(url, username, password);
		}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
	}
	
	// To Close The connection with Database
	public void closeDataBaseConnection() throws SQLException {
		try {
			conn.close();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	// To access the data from Database
	public ResultSet getDataFromDataBase(String query) {
		ResultSet result = null;
		try {
			PropertiesUtility pu = new PropertiesUtility();
			String url = pu.getDatafromProperties("dburl");
			String username = pu.getDatafromProperties("dbusername");
		 	String password = pu.getDatafromProperties("dbpassword");
			Driver driver = new Driver();
		 	DriverManager.registerDriver(driver);
		 	conn = DriverManager.getConnection(url, username, password);
		 	Statement state = conn.createStatement();
		 	 result = state.executeQuery(query);
		 	 conn.close();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return result;
	}
	
	// To write the data back to Database
		public int setDataBackToDataBase(String updateQuery) {
			int result = 0;
			try {
				PropertiesUtility pu = new PropertiesUtility();
				String url = pu.getDatafromProperties("dburl");
				String username = pu.getDatafromProperties("dbusername");
			 	String password = pu.getDatafromProperties("dbpassword");
				Driver driver = new Driver();
			 	DriverManager.registerDriver(driver);
			 	conn = DriverManager.getConnection(url, username, password);
			 	Statement state = conn.createStatement();
			 	 result = state.executeUpdate(updateQuery);
			 	 conn.close();
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
			return result;
		}
		
}
