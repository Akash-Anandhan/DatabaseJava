package com.example.employeemanagement;

import java.time.LocalDate;

public class Employee {
    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private LocalDate hiredDate;

    public Employee() {}

    public Employee(String name, String email, String department, double salary, LocalDate hiredDate) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.hiredDate = hiredDate;
    }

    public Employee(int id, String name, String email, String department, double salary, LocalDate hiredDate) {
        this(name, email, department, salary, hiredDate);
        this.id = id;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public LocalDate getHiredDate() { return hiredDate; }
    public void setHiredDate(LocalDate hiredDate) { this.hiredDate = hiredDate; }

    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s', email='%s', dept='%s', salary=%.2f, hired=%s}",
                id, name, email, department, salary, hiredDate);
    }
}
