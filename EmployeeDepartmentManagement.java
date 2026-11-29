
import java.sql.*;
import java.util.*;

class Employee {
    int employeeId;
    String employeeName;
    String department;
    double salary;

    Employee(int employeeId, String employeeName,
             String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------------");
    }
}

public class EmployeeDepartmentManagement {

    static HashMap<Integer, Employee> employees = new HashMap<>();

    static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    static final String USER = "root";
    static final String PASSWORD = "MySQL@123";

    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Retrieve employees using JDBC and store in HashMap
    static void loadEmployees() {
        try (Connection con = getConnection()) {

            String sql = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            employees.clear();

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.put(e.employeeId, e);
            }

            System.out.println("Employees loaded successfully!");

            rs.close();
            st.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Display all employees using entrySet()
    static void displayEmployees() {
        System.out.println("\n--- ALL EMPLOYEES ---");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            entry.getValue().display();
        }
    }

    // Search employee using get()
    static void searchEmployee(int id) {
        Employee e = employees.get(id);

        if (e != null) {
            System.out.println("Employee Found:");
            e.display();
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Check employee using containsKey()
    static void checkEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists.");
        } else {
            System.out.println("Employee ID does not exist.");
        }
    }

    // Update salary in database and HashMap
    static void updateSalary(int id, double salary) {
        try (Connection con = getConnection()) {

            String sql = "UPDATE employees SET salary=? WHERE employee_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                Employee e = employees.get(id);

                if (e != null) {
                    e.salary = salary;
                }

                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Insert new employee
    static void addEmployee(Employee e) {
        try (Connection con = getConnection()) {

            String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.employeeId);
            ps.setString(2, e.employeeName);
            ps.setString(3, e.department);
            ps.setDouble(4, e.salary);

            ps.executeUpdate();

            employees.put(e.employeeId, e);

            System.out.println("Employee added successfully!");

            ps.close();

        } catch (Exception e1) {
            System.out.println(e1.getMessage());
        }
    }

    // Remove employee from HashMap
    static void removeEmployee(int id) {
        Employee removed = employees.remove(id);

        if (removed != null) {
            System.out.println("Employee removed from HashMap!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Display employees by department
    static void displayDepartment(String dept) {
        System.out.println("\nEmployees in " + dept + " Department:");

        boolean found = false;

        for (Employee e : employees.values()) {
            if (e.department.equalsIgnoreCase(dept)) {
                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees in this department.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadEmployees();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Employees");
            System.out.println("2. Search Employee");
            System.out.println("3. Check Employee ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Add Employee");
            System.out.println("6. Remove Employee");
            System.out.println("7. Display By Department");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayEmployees();
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();
                    searchEmployee(searchId);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int checkId = sc.nextInt();
                    checkEmployee(checkId);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();

                    updateSalary(updateId, salary);
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();

                    addEmployee(new Employee(id, name, dept, sal));
                    break;

                case 6:
                    System.out.print("Enter Employee ID: ");
                    int removeId = sc.nextInt();
                    removeEmployee(removeId);
                    break;

                case 7:
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    displayDepartment(department);
                    break;

                case 8:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
