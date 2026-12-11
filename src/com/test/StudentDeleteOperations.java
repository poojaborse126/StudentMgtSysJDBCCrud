
package com.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDeleteOperations {

    // Delete Student By SID
    public static void deleteStudentById(int sid) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "delete from student1 where sid = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }


    // Delete Students By Course
    public static void deleteStudentsByCourse(String course) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "delete from student1 where course = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, course);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println(result + " student(s) deleted successfully!");
            } else {
                System.out.println("No students found for this course!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
