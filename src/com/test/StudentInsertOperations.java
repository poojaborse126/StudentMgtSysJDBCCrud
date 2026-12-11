
package com.test;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentInsertOperations {

    // 1. Insert one student using Statement
    public static void insertUsingStatement() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "insert into student1 values(1, 'Pooja', 'pooja@gmail.com', 'Java', 25000, 'Pune')";

            Statement st = con.createStatement();

            int result = st.executeUpdate(query);

            if (result > 0) {
                System.out.println("Student inserted successfully using Statement!");
            }

            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // 2. Insert multiple students using PreparedStatement
    public static void insertUsingPreparedStatement() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "insert into student1 values (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            // First student
            ps.setInt(1, 2);
            ps.setString(2, "Radha");
            ps.setString(3, "radha@gmail.com");
            ps.setString(4, "Python");
            ps.setDouble(5, 30000);
            ps.setString(6, "Pune");

            ps.addBatch();

            // Second student
            ps.setInt(1, 3);
            ps.setString(2, "Kaveri");
            ps.setString(3, "kaveri@gmail.com");
            ps.setString(4, "Java");
            ps.setDouble(5, 35000);
            ps.setString(6, "Mumbai");

            ps.addBatch();

            int[] result = ps.executeBatch();

            System.out.println(result.length +
                    " students inserted successfully using PreparedStatement!");

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    

    // 3. Insert one student using PreparedStatement

    public static void insertStudent(int sid, String name, String email,
            String course, double fees, String city) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "insert into student1 values (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, course);
            ps.setDouble(5, fees);
            ps.setString(6, city);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student inserted successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}
