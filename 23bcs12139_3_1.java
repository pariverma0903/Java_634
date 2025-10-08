// Part a: User Login Using Servlet and HTML Form
// 1. HTML Form (login.html)

<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
</head>
<body>
    <h2>Login Form</h2>
    <form action="LoginServlet" method="post">
        Username: <input type="text" name="username" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <input type="submit" value="Login">
    </form>
</body>
</html>

// 2. Servlet (LoginServlet.java)
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class LoginServlet extends HttpServlet {

    // Simple hardcoded validation for demo; replace with DB validation as needed
    private boolean validate(String username, String password) {
        return "admin".equals(username) && "pass123".equals(password);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
                         throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (validate(username, password)) {
            out.println("<h2>Welcome, " + username + "!</h2>");
        } else {
            out.println("<h2>Invalid username or password.</h2>");
            out.println("<a href='login.html'>Try again</a>");
        }
    }
}


// Part b: Display Employee Records with JDBC and Servlet Integration
// 1. Database Table Setup (MySQL)

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(100),
    Salary DOUBLE
);


// 2. Servlet: EmployeeServlet.java
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USER = "root";
    private static final String PASS = "password";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
                         throws ServletException, IOException {
        String empIdParam = request.getParameter("empId");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Employee Records</h2>");
        out.println("<form method='get'>");
        out.println("Search Employee ID: <input type='text' name='empId' />");
        out.println("<input type='submit' value='Search' />");
        out.println("</form>");

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            String query;
            PreparedStatement pst;

            if (empIdParam != null && !empIdParam.isEmpty()) {
                query = "SELECT EmpID, Name, Salary FROM Employee WHERE EmpID = ?";
                pst = con.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(empIdParam));
            } else {
                query = "SELECT EmpID, Name, Salary FROM Employee";
                pst = con.prepareStatement(query);
            }

            ResultSet rs = pst.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");

            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
            }
            if (!found) {
                out.println("<tr><td colspan='3'>No records found</td></tr>");
            }

            out.println("</table>");
            rs.close();
            pst.close();

        } catch (SQLException e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }
    }
}



//Part c: Student Attendance Portal Using JSP and Servlet
// 1. JSP Form: attendance.jsp

<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance</title>
</head>
<body>
    <h2>Attendance Form</h2>
    <form action="AttendanceServlet" method="post">
        Student ID: <input type="text" name="studentId" required /><br><br>
        Date: <input type="date" name="date" required /><br><br>
        Status:
        <select name="status" required>
            <option value="">Select</option>
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select><br><br>
        <input type="submit" value="Submit Attendance" />
    </form>
</body>
</html>

// 2. Servlet: AttendanceServlet.java

  import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

public class AttendanceServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USER = "root";
    private static final String PASS = "password";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
                          throws ServletException, IOException {

        String studentId = request.getParameter("studentId");
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String insertSQL = "INSERT INTO Attendance(StudentID, AttendanceDate, Status) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(insertSQL)) {

            pst.setInt(1, Integer.parseInt(studentId));
            pst.setDate(2, Date.valueOf(date));  // converts String to SQL Date
            pst.setString(3, status);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                out.println("<h3>Attendance recorded successfully!</h3>");
                out.println("<a href='attendance.jsp'>Record Another</a>");
            } else {
                out.println("<h3>Error recording attendance.</h3>");
            }
        } catch (SQLException e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}


// 3. Attendance Table Schema (MySQL)

CREATE TABLE Attendance (
    AttendanceID INT AUTO_INCREMENT PRIMARY KEY,
    StudentID INT,
    AttendanceDate DATE,
    Status VARCHAR(10)
);


  
