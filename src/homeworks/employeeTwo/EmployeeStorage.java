package homeworks.employeeTwo;

import homeworks.employeeTwo.exception.CompanyNotFoundException;
import homeworks.employeeTwo.exception.DuplicateEmployeeException;
import homeworks.employeeTwo.exception.EmployeeNotFoundException;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size;

    public void addEmployee(Employee employee, CompanyStorage companyStorage)
            throws DuplicateEmployeeException, CompanyNotFoundException {

        if (employee == null) {
            return;
        }

        if (findByIdOrNull(employee.getEmployeeID()) != null) {
            throw new DuplicateEmployeeException(
                    "Employee with ID " + employee.getEmployeeID() + " already exists."
            );
        }
        companyStorage.getById(employee.getCompany());
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
    }

    private void extend() {
        Employee[] temp = new Employee[employees.length + 10];
        for (int i = 0; i < size; i++) {
            temp[i] = employees[i];
        }
        employees = temp;
    }

    private Employee findByIdOrNull(String employeeID) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeID)) {
                return employees[i];
            }
        }
        return null;
    }
    public Employee findEmployeeByID(String employeeID)
            throws EmployeeNotFoundException {
        Employee employee = findByIdOrNull(employeeID);

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee with ID " + employeeID + " not found.");
        }
        return employee;
    }

    public void printAllEmployees() {
        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            System.out.println(employees[i]);
            System.out.println("-------------------------");
        }
    }

    public void searchByCompanyName(String companyName, CompanyStorage companyStorage) throws CompanyNotFoundException {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            Company company =
                    companyStorage.getById(employees[i].getCompany());

            if (company.getName().equalsIgnoreCase(companyName)) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for company " + companyName + ".");
        }
    }

    public void printEmployeesByCompanyId(String companyId) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().equals(companyId)) {
                printShortEmployee(employees[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for this company.");
        }
    }

    public void printEmployeesByStatus(EmployeeStatus status) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                printShortEmployee(employees[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found with status " + status);
        }
    }

    public void printEmployeesByDepartment(Department department) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                printShortEmployee(employees[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found in department " + department + ".");
        }
    }
    public void changeEmployeeCompany(String employeeID, String newCompanyId, CompanyStorage companyStorage) throws EmployeeNotFoundException, CompanyNotFoundException {
        Employee employee = findEmployeeByID(employeeID);
        companyStorage.getById(newCompanyId);
        employee.setCompany(newCompanyId);
    }

    public void printEmployeeCompany(String employeeID, CompanyStorage companyStorage) throws EmployeeNotFoundException, CompanyNotFoundException {
        Employee employee = findEmployeeByID(employeeID);
        Company company = companyStorage.getById(employee.getCompany());
        System.out.println(employee.getName() + " works at " + company.getName() + " (ID: " + company.getCompanyId() + ")");
    }

    public void changeEmployeeSalary(String employeeID, double newSalary) throws EmployeeNotFoundException {
        Employee employee = findEmployeeByID(employeeID);
        System.out.println("Current salary: " + employee.getSalary());
        employee.setSalary(newSalary);
    }

    public void changeEmployeeStatus(String employeeID, EmployeeStatus status) throws EmployeeNotFoundException {
        Employee employee = findEmployeeByID(employeeID);
        employee.setStatus(status);
    }

    public void printEmployeesByMinimumSalary(double minimumSalary) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getSalary() >= minimumSalary) {
                System.out.println(employees[i]);
                System.out.println("-------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found with this salary.");
        }
    }

    public boolean deleteEmployeeByID(String employeeID) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeID)) {
                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }
                employees[--size] = null;
                return true;
            }
        }
        return false;
    }

    private void printShortEmployee(Employee employee) {
        System.out.println(employee.getEmployeeID() + " - " + employee.getName() + " " + employee.getSurname());
    }
}