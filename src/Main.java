package com.example.employeemanagement;

import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.sql.SQLException;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {
        System.out.println("=== Employee JDBC App ===");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addEmployee(); break;
                    case "2": listAll(); break;
                    case "3": viewById(); break;
                    case "4": updateEmployee(); break;
                    case "5": deleteEmployee(); break;
                    case "0": System.out.println("Goodbye!"); return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.err.println("Database error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Add employee");
        System.out.println("2) View all employees");
        System.out.println("3) View employee by ID");
        System.out.println("4) Update employee");
        System.out.println("5) Delete employee");
        System.out.println("0) Exit");
        System.out.print("Select: ");
    }

    private static void addEmployee() throws SQLException {
        System.out.print("Name: "); String name = scanner.nextLine().trim();
        System.out.print("Email: "); String email = scanner.nextLine().trim();
        System.out.print("Department: "); String dept = scanner.nextLine().trim();
        System.out.print("Salary: "); double salary = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Hired date (YYYY-MM-DD): ");
        LocalDate hired = parseDate(scanner.nextLine().trim());

        Employee e = new Employee(name, email, dept, salary, hired);
        Employee created = dao.addEmployee(e);
        System.out.println("Created: " + created);
    }

    private static void listAll() throws SQLException {
        List<Employee> list = dao.getAllEmployees();
        if (list.isEmpty()) System.out.println("No employees found.");
        else list.forEach(System.out::println);
    }

    private static void viewById() throws SQLException {
        System.out.print("Enter employee ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Employee e = dao.getEmployeeById(id);
        System.out.println(e == null ? "Not found." : e);
    }

    private static void updateEmployee() throws SQLException {
        System.out.print("Enter employee ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Employee e = dao.getEmployeeById(id);
        if (e == null) { System.out.println("Employee not found."); return; }

        System.out.println("Press Enter to keep current value.");
        System.out.print("Name ["+e.getName()+"]: ");
        String v = scanner.nextLine().trim(); if (!v.isEmpty()) e.setName(v);
        System.out.print("Email ["+e.getEmail()+"]: ");
        v = scanner.nextLine().trim(); if (!v.isEmpty()) e.setEmail(v);
        System.out.print("Department ["+e.getDepartment()+"]: ");
        v = scanner.nextLine().trim(); if (!v.isEmpty()) e.setDepartment(v);
        System.out.print("Salary ["+e.getSalary()+"]: ");
        v = scanner.nextLine().trim(); if (!v.isEmpty()) e.setSalary(Double.parseDouble(v));
        System.out.print("Hired date ["+e.getHiredDate()+"] (YYYY-MM-DD): ");
        v = scanner.nextLine().trim(); if (!v.isEmpty()) e.setHiredDate(parseDate(v));

        boolean ok = dao.updateEmployee(e);
        System.out.println(ok ? "Updated successfully." : "Update failed.");
    }

    private static void deleteEmployee() throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Are you sure? (y/N): ");
        String ans = scanner.nextLine().trim();
        if (ans.equalsIgnoreCase("y")) {
            boolean ok = dao.deleteEmployee(id);
            System.out.println(ok ? "Deleted." : "Delete failed or not found.");
        } else {
            System.out.println("Aborted.");
        }
    }

    private static LocalDate parseDate(String s) {
        try {
            return LocalDate.parse(s);
        } catch (DateTimeParseException ex) {
            System.out.println("Invalid date format. Expected YYYY-MM-DD. Using today.");
            return LocalDate.now();
        }
    }
}
