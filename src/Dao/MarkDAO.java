package Dao;

import Model.Mark;
import Util.DBConnection;

import java.sql.*;

public class MarkDAO {


    public void addMark(Mark mark) {

        String sql = "INSERT INTO marks(student_id, course_id, marks) VALUES (?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, mark.getStudentId());
            stmt.setInt(2, mark.getCourseId());
            stmt.setFloat(3, mark.getMarks());

            stmt.executeUpdate();
            System.out.println("Mark added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void getStudentMarks(int studentId) {

        String sql = """
                SELECT s.first_name, s.last_name, c.course_name, m.marks
                FROM marks m
                JOIN students s ON m.student_id = s.id
                JOIN courses c ON m.course_id = c.id
                WHERE s.id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("first_name") + " " +
                                rs.getString("last_name") + " | " +
                                rs.getString("course_name") + " | Marks: " +
                                rs.getFloat("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void updateMark(Mark mark) {

        String sql = "UPDATE marks SET marks=? WHERE student_id=? AND course_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setFloat(1, mark.getMarks());
            stmt.setInt(2, mark.getStudentId());
            stmt.setInt(3, mark.getCourseId());

            stmt.executeUpdate();
            System.out.println("Mark updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteMark(int studentId, int courseId) {

        String sql = "DELETE FROM marks WHERE student_id=? AND course_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);

            stmt.executeUpdate();
            System.out.println("Mark deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}