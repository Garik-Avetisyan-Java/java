package homeworks.employeeTwo;

import homeworks.employeeTwo.exception.EmployeeAlreadyFiredException;
import homeworks.employeeTwo.exception.InvalidSalaryException;

import java.util.Objects;

public class Employee {
    private static final double MAX_SALARY = 10_000_000;
    private String name;
    private String surname;
    private String employeeID;
    private double salary;
    private String company;
    private String position;
    private EmployeeStatus status;
    private Department department;
    public Employee() {
        this.status = EmployeeStatus.ACTIVE;
        this.department = Department.ENGINEERING;
    }

    public Employee(String name, String surname, String employeeID, double salary, String company, String position, Department department) {
        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        this.company = company;
        this.position = position;
        this.status = EmployeeStatus.ACTIVE;
        this.department = department;
        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setSalary(double salary) {
        if (salary <= 0) {throw new InvalidSalaryException("Salary must be greater than 0.");
        }

        if (salary > MAX_SALARY) {
            throw new InvalidSalaryException("Salary cannot exceed 10000000.");
        }

        this.salary = salary;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setStatus(EmployeeStatus status) {
        if (this.status == EmployeeStatus.FIRED && status == EmployeeStatus.FIRED) {
            throw new EmployeeAlreadyFiredException("Employee " + employeeID + " is already fired.");
        }
        this.status = status;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Name: " + name
                + "\nSurname: " + surname
                + "\nEmployee ID: " + employeeID
                + "\nSalary: " + salary
                + "\nCompany ID: " + company
                + "\nPosition: " + position
                + "\nStatus: " + status
                + "\nDepartment: " + department
                + (department == null ? "" :
                " - " + department.getDescription());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Employee employee = (Employee) obj;
        return Objects.equals(employeeID, employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeID);
    }
}