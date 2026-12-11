
package com.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentUpdateOperations {

	// Update Student Name
	public static void updateStudentName(int sid, String name) {

		try {
			Connection con = DBConnection.getConnection();

			String query = "update student1 set name = ? where sid = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, name);
			ps.setInt(2, sid);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Student name updated successfully!");
			} else {
				System.out.println("Student not found!");
			}

			ps.close();
			con.close();

		} catch (SQLException e) {
			System.out.println(e);
		}
	}

	// Update Student Fees
	public static void updateStudentFees(int sid, double fees) {

		try {
			Connection con = DBConnection.getConnection();

			String query = "update student1 set fees = ? where sid = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setDouble(1, fees);
			ps.setInt(2, sid);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Student fees updated successfully!");
			} else {
				System.out.println("Student not found!");
			}

			ps.close();
			con.close();

		} catch (SQLException e) {
			System.out.println(e);
		}
	}

	// Update Student City
	public static void updateStudentCity(int sid, String city) {

		try {
			Connection con = DBConnection.getConnection();

			String query = "update student1 set city = ? where sid = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, city);
			ps.setInt(2, sid);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Student city updated successfully!");
			} else {
				System.out.println("Student not found!");
			}

			ps.close();
			con.close();

		} catch (SQLException e) {
			System.out.println(e);
		}
	}
}
