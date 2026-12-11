
package com.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentSelectOperations {

    // 1. Display all student records
    public static void displayAllStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from student1";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("SID: " + rs.getInt("sid"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Fees: " + rs.getDouble("fees"));
                System.out.println("City: " + rs.getString("city"));

                System.out.println("........................");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 2. Display a particular student using SID
    public static void displayStudentById(int sid) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from student1 where sid = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("SID: " + rs.getInt("sid"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Fees: " + rs.getDouble("fees"));
                System.out.println("City: " + rs.getString("city"));

            } else {
                System.out.println("Student not found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 3. Display students belonging to a particular course
    public static void displayStudentsByCourse(String course) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from student1 where course = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, course);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("SID: " + rs.getInt("sid"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 4. Display students whose fees are greater than 20000
    public static void displayStudentsByFees() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from student1 where fees > 20000";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("SID: " + rs.getInt("sid"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Fees: " + rs.getDouble("fees"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 5. Display students belonging to Pune city
    public static void displayStudentsByCity() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from student1 where city = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "Pune");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("SID: " + rs.getInt("sid"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("City: " + rs.getString("city"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
