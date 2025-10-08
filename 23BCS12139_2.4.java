//Part a: Connecting to MySQL and Fetching Data from Employee Table

import java.sql.*;

public class JdbcFetchEmployee {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database";  // replace with your DB name
        String user = "root"; // your username
        String password = "password"; // your password

        String query = "SELECT EmpID, Name, Salary FROM Employee";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("EmpID\tName\tSalary");
            while (rs.next()) {
                int empId = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.println(empId + "\t" + name + "\t" + salary);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


//Part b: CRUD Operations on Product Table Using JDBC with Transaction Handlingimport java.sql.*;
import java.util.Scanner;

public class ProductCRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USER = "root";
    private static final String PASS = "password";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\nMenu: 1-Create 2-Read 3-Update 4-Delete 5-Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1: createProduct(sc); break;
                case 2: readProducts(); break;
                case 3: updateProduct(sc); break;
                case 4: deleteProduct(sc); break;
                case 5: System.out.println("Exiting..."); sc.close(); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void createProduct(Scanner sc) {
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        String sql = "INSERT INTO Product(ProductName, Price, Quantity) VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, qty);

            int rows = pst.executeUpdate();
            System.out.println(rows + " product inserted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void readProducts() {
        String sql = "SELECT ProductID, ProductName, Price, Quantity FROM Product";
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("ID\tName\tPrice\tQuantity");
            while (rs.next()) {
                System.out.printf("%d\t%s\t%.2f\t%d%n",
                    rs.getInt("ProductID"),
                    rs.getString("ProductName"),
                    rs.getDouble("Price"),
                    rs.getInt("Quantity"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateProduct(Scanner sc) {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter new Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        String sql = "UPDATE Product SET ProductName=?, Price=?, Quantity=? WHERE ProductID=?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            pst.setString(1, name);
            pst.setDouble(2, price);
            pst.setInt(3, qty);
            pst.setInt(4, id);

            int rows = pst.executeUpdate();
            if (rows == 1) {
                con.commit();
                System.out.println("Product updated successfully.");
            } else {
                con.rollback();
                System.out.println("Product ID not found. Update failed.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM Product WHERE ProductID=?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            con.setAutoCommit(false);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows == 1) {
                con.commit();
                System.out.println("Product deleted successfully.");
            } else {
                con.rollback();
                System.out.println("Product ID not found. Delete failed.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


//Part c: Student Management Application Using JDBC and MVC Architecture

public class Student {
    private int studentID;
    private String name;
    private String department;
    private double marks;

    public Student(int studentID, String name, String department, double marks) {
        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    // Getters and setters

    public int getStudentID() { return studentID; }
    public void setStudentID(int studentID) { this.studentID = studentID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return studentID + "\t" + name + "\t" + department + "\t" + marks;
    }
}
