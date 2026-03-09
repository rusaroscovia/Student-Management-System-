package Dao;

import Model.Course;
import Util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {


    public void addCourse(Course course) {

        String sql = "INSERT INTO courses(course_name, course_description) VALUES (?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, course.getCourseName());
            stmt.setString(2, course.getDescription());

            stmt.executeUpdate();
            System.out.println("Course added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Course> getAllCourses() {

        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Course c = new Course();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setDescription(rs.getString("course_description"));

                courses.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return courses;
    }

    public Course getCourseById(int id) {

        String sql = "SELECT * FROM courses WHERE id=?";
        Course c = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                c = new Course();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setDescription(rs.getString("course_description"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }


    public void updateCourse(Course course) {

        String sql = "UPDATE courses SET course_name=?, course_description=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, course.getCourseName());
            stmt.setString(2, course.getDescription());
            stmt.setInt(3, course.getId());

            stmt.executeUpdate();
            System.out.println("Course updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteCourse(int id) {

        String sql = "DELETE FROM courses WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Course deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}