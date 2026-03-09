package UI;

import Dao.StudentDAO;
import Dao.CourseDAO;
import Dao.MarkDAO;
import Model.Student;
import Model.Course;
import Model.Mark;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        MarkDAO markDAO = new MarkDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("a. Add Student");
            System.out.println("b. View Student");
            System.out.println("c. Update Student");
            System.out.println("d. Delete Student");

            System.out.println("e. Add Course");
            System.out.println("f. Get All Courses");
            System.out.println("g. View Course");
            System.out.println("h. Update Course");
            System.out.println("i. Delete Course");

            System.out.println("j. Add Mark");
            System.out.println("k. View Student Marks");
            System.out.println("l. Update Student Mark");
            System.out.println("m. Delete Student Mark");

            System.out.println("n. Exit");

            System.out.print("Choose option: ");
            String choice = sc.nextLine();

            switch (choice) {


                case "1":

                    System.out.print("First Name: ");
                    String fn = sc.nextLine();

                    System.out.print("Last Name: ");
                    String ln = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Date of Birth (YYYY-MM-DD): ");
                    LocalDate dob = LocalDate.parse(sc.nextLine());

                    Student student = new Student(fn, ln, email, dob);

                    studentDAO.addStudent(student);

                    break;


                case "2":

                    System.out.print("Enter Student ID: ");
                    int sid = Integer.parseInt(sc.nextLine());

                    Student s = studentDAO.getStudentById(sid);

                    if (s != null) {

                        System.out.println("ID: " + s.getId());
                        System.out.println("Name: " + s.getFirstName() + " " + s.getLastName());
                        System.out.println("Email: " + s.getEmail());
                        System.out.println("DOB: " + s.getDateOfBirth());

                    } else {

                        System.out.println("Student not found");
                    }

                    break;


                case "3":

                    System.out.print("Student ID: ");
                    int usid = Integer.parseInt(sc.nextLine());

                    System.out.print("New First Name: ");
                    String ufn = sc.nextLine();

                    System.out.print("New Last Name: ");
                    String uln = sc.nextLine();

                    System.out.print("New Email: ");
                    String uemail = sc.nextLine();

                    System.out.print("New DOB (YYYY-MM-DD): ");
                    LocalDate udob = LocalDate.parse(sc.nextLine());

                    Student updatedStudent = new Student(ufn, uln, uemail, udob);
                    updatedStudent.setId(usid);

                    studentDAO.updateStudent(updatedStudent);

                    break;


                case "4":

                    System.out.print("Student ID to delete: ");
                    int dsid = Integer.parseInt(sc.nextLine());

                    studentDAO.deleteStudent(dsid);

                    break;


                case "5":

                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Course Description: ");
                    String cdesc = sc.nextLine();

                    Course course = new Course(cname, cdesc);

                    courseDAO.addCourse(course);

                    break;


                case "6":

                    courseDAO.getAllCourses().forEach(c ->
                            System.out.println(
                                    c.getId() + " | " +
                                            c.getCourseName() + " | " +
                                            c.getDescription()
                            )
                    );

                    break;


                case "7":

                    System.out.print("Course ID: ");
                    int cid = Integer.parseInt(sc.nextLine());

                    Course c = courseDAO.getCourseById(cid);

                    if (c != null) {

                        System.out.println("ID: " + c.getId());
                        System.out.println("Name: " + c.getCourseName());
                        System.out.println("Description: " + c.getDescription());

                    } else {

                        System.out.println("Course not found");
                    }

                    break;


                case "8":

                    System.out.print("Course ID: ");
                    int ucid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Course Name: ");
                    String ucname = sc.nextLine();

                    System.out.print("New Description: ");
                    String ucdesc = sc.nextLine();

                    Course updatedCourse = new Course(ucname, ucdesc);
                    updatedCourse.setId(ucid);

                    courseDAO.updateCourse(updatedCourse);

                    break;

                case "9":

                    System.out.print("Course ID to delete: ");
                    int dcid = Integer.parseInt(sc.nextLine());

                    courseDAO.deleteCourse(dcid);

                    break;


                case "10":

                    System.out.print("Student ID: ");
                    int msid = Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    int mcid = Integer.parseInt(sc.nextLine());

                    System.out.print("Marks: ");
                    float marks = Float.parseFloat(sc.nextLine());

                    Mark mark = new Mark(msid, mcid, marks);

                    markDAO.addMark(mark);

                    break;


                case "11":

                    System.out.print("Student ID: ");
                    int smid = Integer.parseInt(sc.nextLine());

                    markDAO.getStudentMarks(smid);

                    break;


                case "12":

                    System.out.print("Student ID: ");
                    int usmid = Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    int ucmid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Marks: ");
                    float newMarks = Float.parseFloat(sc.nextLine());

                    Mark updatedMark = new Mark(usmid, ucmid, newMarks);

                    markDAO.updateMark(updatedMark);

                    break;


                case "13":

                    System.out.print("Student ID: ");
                    int dsmid = Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    int dcmid = Integer.parseInt(sc.nextLine());

                    markDAO.deleteMark(dsmid, dcmid);

                    break;


                case "n":

                    System.out.println("Exiting system...");
                    System.exit(0);

                default:

                    System.out.println("Invalid option");

            }
        }
    }
}