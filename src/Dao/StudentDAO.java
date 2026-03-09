package Dao;

import Model.Student;
import Util.DBConnection;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students(first_name,last_name,email,date_of_birth) VALUES (?,?,?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());
            stmt.setString(3, student.getEmail());
            stmt.setDate(4, Date.valueOf(student.getDateOfBirth()));

            stmt.executeUpdate();

            System.out.println("Student added successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public Student getStudentById(int id) {

        String sql = "SELECT * FROM students WHERE id=?";
        Student s = null;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1,id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {

                s = new Student();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setEmail(rs.getString("email"));
                s.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setEmail(rs.getString("email"));
                s.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());

                students.add(s);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    public void updateStudent(Student student) {

        String sql = "UPDATE students SET first_name=?, last_name=?, email=?, date_of_birth=? WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());
            stmt.setString(3, student.getEmail());
            stmt.setDate(4, Date.valueOf(student.getDateOfBirth()));
            stmt.setInt(5, student.getId());

            stmt.executeUpdate();

            System.out.println("Student updated");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1,id);

            stmt.executeUpdate();

            System.out.println("Student deleted");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}