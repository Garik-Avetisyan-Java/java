package homeworks.employeeTwo;

import homeworks.employeeTwo.exception.*;

import java.util.Scanner;

public class EmployeeDemo {
    private static EmployeeStatus readStatus(Scanner scanner) {
        System.out.print("Enter status: ");
        return EmployeeStatus.valueOf(scanner.nextLine().trim().toUpperCase());
    }
    private static Department readDepartment(Scanner scanner) {
        System.out.print("Enter department: ");
        return Department.valueOf(scanner.nextLine().trim().toUpperCase());
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();
        boolean running = true;
        while (running) {
            System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");
            System.out.println("0  - EXIT");
            System.out.println("1  - ADD EMPLOYEE");
            System.out.println("2  - PRINT ALL EMPLOYEES");
            System.out.println("3  - SEARCH EMPLOYEE BY ID");
            System.out.println("4  - SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println("5  - ADD COMPANY");
            System.out.println("6  - PRINT ALL COMPANIES");
            System.out.println("7  - SEARCH COMPANY BY ID");
            System.out.println("8  - PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("9  - CHANGE EMPLOYEE COMPANY");
            System.out.println("10 - PRINT EMPLOYEE COMPANY");
            System.out.println("11 - CHANGE EMPLOYEE STATUS");
            System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
            System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
            System.out.println("14 - CHANGE EMPLOYEE SALARY");
            System.out.println("15 - PRINT AVAILABLE STATUSES");
            System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");
            System.out.println("17 - SEARCH EMPLOYEES BY MINIMUM SALARY");
            System.out.println("18 - DELETE EMPLOYEE BY ID");
            System.out.println("=========================================");
            System.out.print("Input: ");
            try {
                int command = Integer.parseInt(scanner.nextLine().trim());
                switch (command) {
                    case 0:
                        running = false;
                        System.out.println("Program finished.");
                        break;
                    case 1: {
                        System.out.print("Enter employee name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter employee surname: ");
                        String surname = scanner.nextLine();
                        System.out.print("Enter employee ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter salary: ");
                        double salary = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter company ID: ");
                        String companyId = scanner.nextLine();
                        System.out.print("Enter position: ");
                        String position = scanner.nextLine();
                        Department department = readDepartment(scanner);
                        Employee employee = new Employee(name, surname, id, salary, companyId, position, department);
                        employeeStorage.addEmployee(employee, companyStorage);
                        System.out.println("Employee successfully added!");
                        break;
                    }
                    case 2:
                        employeeStorage.printAllEmployees();
                        break;
                    case 3: {
                        System.out.print("Enter employee ID: ");
                        Employee employee = employeeStorage.findEmployeeByID(scanner.nextLine());
                        System.out.println(employee);
                        break;
                    }
                    case 4:
                        System.out.print("Enter company name: ");
                        employeeStorage.searchByCompanyName(scanner.nextLine(), companyStorage);
                        break;
                    case 5: {
                        System.out.print("Enter company ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter company name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter industry: ");
                        String industry = scanner.nextLine();
                        System.out.print("Enter country: ");
                        String country = scanner.nextLine();
                        Company company = new Company(id, name, industry, country);
                        companyStorage.addCompany(company);
                        System.out.println("Company successfully added!");
                        break;
                    }
                    case 6:
                        companyStorage.printAll();
                        break;
                    case 7: {
                        System.out.print("Enter company ID: ");
                        Company company = companyStorage.getById(scanner.nextLine());
                        System.out.println(company);
                        break;
                    }
                    case 8:
                        System.out.print("Enter company ID: ");
                        companyStorage.printCompanyEmployees(scanner.nextLine(), employeeStorage);
                        break;
                    case 9: {
                        System.out.print("Enter employee ID: ");
                        String employeeId = scanner.nextLine();
                        System.out.print("Enter new company ID: ");
                        String newCompanyId = scanner.nextLine();
                        employeeStorage.changeEmployeeCompany(employeeId, newCompanyId, companyStorage);
                        System.out.println("Employee company successfully changed.");
                        break;
                    }
                    case 10:
                        System.out.print("Enter employee ID: ");
                        employeeStorage.printEmployeeCompany(scanner.nextLine(), companyStorage);
                        break;
                    case 11: {
                        System.out.print("Enter employee ID: ");
                        String employeeId = scanner.nextLine();
                        Employee employee = employeeStorage.findEmployeeByID(employeeId);
                        System.out.println(
                                "Current status: " + employee.getStatus()
                        );
                        EmployeeStatus status = readStatus(scanner);
                        employee.setStatus(status);
                        System.out.println(
                                "Employee status successfully updated."
                        );
                        break;
                    }
                    case 12: {
                        EmployeeStatus status = readStatus(scanner);
                        employeeStorage.printEmployeesByStatus(status);
                        break;
                    }
                    case 13: {
                        Department department = readDepartment(scanner);
                        employeeStorage.printEmployeesByDepartment(department);
                        break;
                    }
                    case 14: {
                        System.out.print("Enter employee ID: ");
                        String employeeId = scanner.nextLine();
                        Employee employee = employeeStorage.findEmployeeByID(employeeId);
                        System.out.println("Current salary: " + employee.getSalary());
                        System.out.print("Enter new salary: ");
                        double salary = Double.parseDouble(scanner.nextLine());
                        employeeStorage.changeEmployeeSalary(employeeId, salary);
                        System.out.println("Salary successfully updated.");
                        break;
                    }
                    case 15:
                        System.out.println("Available statuses:");
                        for (EmployeeStatus status : EmployeeStatus.values()) {
                            System.out.println(status);
                        }
                        break;
                    case 16:
                        System.out.println("Available departments:");
                        for (Department department : Department.values()) {
                            System.out.println(department + " - " + department.getDescription());
                        }
                        break;
                    case 17:
                        System.out.print("Enter minimum salary: ");
                        double minimumSalary = Double.parseDouble(scanner.nextLine());
                        employeeStorage.printEmployeesByMinimumSalary(minimumSalary);
                        break;
                    case 18:
                        System.out.print("Enter employee ID: ");
                        String deleteId = scanner.nextLine();
                        if (employeeStorage.deleteEmployeeByID(deleteId)) {
                            System.out.println("Employee successfully deleted!");
                        } else {
                            System.out.println("Employee with ID " + deleteId + " not found.");
                        }
                        break;
                    default:
                        System.out.println("Invalid command. Please try again.");
                        break;
                }
            } catch (EmployeeNotFoundException | CompanyNotFoundException | DuplicateEmployeeException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidSalaryException | EmployeeAlreadyFiredException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } finally {
                System.out.println("Operation finished.");
            }
        }
        scanner.close();
    }
}