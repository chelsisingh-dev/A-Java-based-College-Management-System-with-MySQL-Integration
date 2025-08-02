import java.sql.*;
import java.util.Scanner;

public class CollegeDatabase {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db"; // DB name
        String user = "root"; // your MySQL username
        String password = "Chelsi@123"; // your MySQL password ("" if none)

        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Connect
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to MySQL!");

            // Step 2: Insert into students
            System.out.println("Enter Student Details:");
            System.out.print("Name: ");
            String sname = sc.nextLine();
            System.out.print("Email: ");
            String semail = sc.nextLine();
            System.out.print("Course: ");
            String scourse = sc.nextLine();
            System.out.print("Year: ");
            int syear = sc.nextInt();
            sc.nextLine(); // clear buffer

            PreparedStatement psStudent = conn.prepareStatement(
                    "INSERT INTO students (name, email, course, year) VALUES (?, ?, ?, ?)"
            );
            psStudent.setString(1, sname);
            psStudent.setString(2, semail);
            psStudent.setString(3, scourse);
            psStudent.setInt(4, syear);
            psStudent.executeUpdate();
            System.out.println("✅ Student Added!");

            // Step 3: Insert into faculty
            System.out.println("\nEnter Faculty Details:");
            System.out.print("Name: ");
            String fname = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();
            System.out.print("Email: ");
            String femail = sc.nextLine();

            PreparedStatement psFaculty = conn.prepareStatement(
                    "INSERT INTO faculty (name, department, email) VALUES (?, ?, ?)"
            );
            psFaculty.setString(1, fname);
            psFaculty.setString(2, dept);
            psFaculty.setString(3, femail);
            psFaculty.executeUpdate();
            System.out.println("✅ Faculty Added!");

            // Step 4: Insert into courses
            System.out.println("\nEnter Course Details:");
            System.out.print("Course Name: ");
            String cname = sc.nextLine();
            System.out.print("Course Code: ");
            String ccode = sc.nextLine();
            System.out.print("Credits: ");
            int credits = sc.nextInt();

            PreparedStatement psCourse = conn.prepareStatement(
                    "INSERT INTO courses (course_name, course_code, credits) VALUES (?, ?, ?)"
            );
            psCourse.setString(1, cname);
            psCourse.setString(2, ccode);
            psCourse.setInt(3, credits);
            psCourse.executeUpdate();
            System.out.println("✅ Course Added!");

            conn.close();
            sc.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
C