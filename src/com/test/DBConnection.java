package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class DBConnection {

	public static Connection getConnection() throws SQLException {

		Driver driver = new Driver();
		//System.out.println("Driver Loaded........");

		String url = "jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true";

		String username = "root";

		String password = "root";

		Connection con = DriverManager.getConnection(url, username, password);
     //   System.out.println("Database Connected Successfully!");

		return con;
	}

	public static void main(String[] args) {

		try {
			Connection con = getConnection();

			System.out.println("Database Connected Successfully!");

			con.close();

		} catch (SQLException e) {
			System.out.println(e);
		}
	}
}