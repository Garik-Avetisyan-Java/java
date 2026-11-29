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
            printMenu();
            System.out.print("Input: ");
            try {
                int command = Integer.parseInt(scanner.nextLine().trim());
                switch (command) {
                    case 0:
                        running = exitProgram();
                        break;
                    case 1:
                        addEmployee(scanner, employeeStorage, companyStorage);
                        break;
                    case 2:
                        printAllEmployees(employeeStorage);
                        break;
                    case 3:
                        searchEmployeeById(scanner, employeeStorage);
                        break;
                    case 4:
                        searchEmployeesByCompanyName(
                                scanner, employeeStorage, companyStorage
                        );
                        break;
                    case 5:
                        addCompany(scanner, companyStorage);
                        break;
                    case 6:
                        printAllCompanies(companyStorage);
                        break;
                    case 7:
                        searchCompanyById(scanner, companyStorage);
                        break;
                    case 8:
                        printEmployeesByCompanyId(
                                scanner, companyStorage, employeeStorage
                        );
                        break;

                    case 9:
                        changeEmployeeCompany(scanner, employeeStorage, companyStorage);
                        break;
                    case 10:
                        printEmployeeCompany(scanner, employeeStorage, companyStorage);
                        break;
                    case 11:
                        changeEmployeeStatus(scanner, employeeStorage);
                        break;
                    case 12:
                        searchEmployeesByStatus(scanner, employeeStorage);
                        break;
                    case 13:
                        searchEmployeesByDepartment(scanner, employeeStorage);
                        break;
                    case 14:
                        changeEmployeeSalary(scanner, employeeStorage);
                        break;
                    case 15:
                        printAvailableStatuses();
                        break;
                    case 16:
                        printAvailableDepartments();
                        break;
                    case 17:
                        searchEmployeesByMinimumSalary(scanner, employeeStorage);
                        break;
                    case 18:
                        deleteEmployeeById(scanner, employeeStorage);
                        break;
                    default:
                        printInvalidCommand();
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

    private static void printMenu() {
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
    }

    private static boolean exitProgram() {
        System.out.println("Program finished.");
        return false;
    }

    private static void addEmployee(
            Scanner scanner,
            EmployeeStorage employeeStorage,
            CompanyStorage companyStorage
    ) throws DuplicateEmployeeException, CompanyNotFoundException {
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
    }

    private static void printAllEmployees(EmployeeStorage employeeStorage) {
        employeeStorage.printAllEmployees();
    }

    private static void searchEmployeeById(Scanner scanner, EmployeeStorage employeeStorage) throws EmployeeNotFoundException {
        System.out.print("Enter employee ID: ");
        Employee employee = employeeStorage.findEmployeeByID(scanner.nextLine());
        System.out.println(employee);
    }

    private static void searchEmployeesByCompanyName(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) throws CompanyNotFoundException {
        System.out.print("Enter company name: ");
        employeeStorage.searchByCompanyName(scanner.nextLine(), companyStorage);
    }

    private static void addCompany(Scanner scanner, CompanyStorage companyStorage) {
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
    }

    private static void printAllCompanies(CompanyStorage companyStorage) {
        companyStorage.printAll();
    }

    private static void searchCompanyById(Scanner scanner, CompanyStorage companyStorage) throws CompanyNotFoundException {
        System.out.print("Enter company ID: ");
        Company company = companyStorage.getById(scanner.nextLine());
        System.out.println(company);
    }

    private static void printEmployeesByCompanyId(Scanner scanner, CompanyStorage companyStorage, EmployeeStorage employeeStorage) throws CompanyNotFoundException {
        System.out.print("Enter company ID: ");
        companyStorage.printCompanyEmployees(scanner.nextLine(), employeeStorage);
    }

    private static void changeEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) throws EmployeeNotFoundException, CompanyNotFoundException {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        System.out.print("Enter new company ID: ");
        String newCompanyId = scanner.nextLine();
        employeeStorage.changeEmployeeCompany(employeeId, newCompanyId, companyStorage);
        System.out.println("Employee company successfully changed.");
    }

    private static void printEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) throws EmployeeNotFoundException, CompanyNotFoundException {
        System.out.print("Enter employee ID: ");
        employeeStorage.printEmployeeCompany(scanner.nextLine(), companyStorage);
    }

    private static void changeEmployeeStatus(Scanner scanner, EmployeeStorage employeeStorage) throws EmployeeNotFoundException {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        Employee employee = employeeStorage.findEmployeeByID(employeeId);
        System.out.println("Current status: " + employee.getStatus());
        EmployeeStatus status = readStatus(scanner);
        employee.setStatus(status);
        System.out.println("Employee status successfully updated.");
    }

    private static void searchEmployeesByStatus(Scanner scanner, EmployeeStorage employeeStorage) {
        EmployeeStatus status = readStatus(scanner);
        employeeStorage.printEmployeesByStatus(status);
    }

    private static void searchEmployeesByDepartment(Scanner scanner, EmployeeStorage employeeStorage) {
        Department department = readDepartment(scanner);
        employeeStorage.printEmployeesByDepartment(department);
    }

    private static void changeEmployeeSalary(Scanner scanner, EmployeeStorage employeeStorage) throws EmployeeNotFoundException {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        System.out.print("Enter new salary: ");
        double salary = Double.parseDouble(scanner.nextLine());
        employeeStorage.changeEmployeeSalary(employeeId, salary);
        System.out.println("Salary successfully updated.");
    }

    private static void printAvailableStatuses() {
        System.out.println("Available statuses:");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAvailableDepartments() {
        System.out.println("Available departments:");
        for (Department department : Department.values()) {
            System.out.println(department + " - " + department.getDescription());
        }
    }

    private static void searchEmployeesByMinimumSalary(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter minimum salary: ");
        double minimumSalary = Double.parseDouble(scanner.nextLine());
        employeeStorage.printEmployeesByMinimumSalary(minimumSalary);
    }

    private static void deleteEmployeeById(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter employee ID: ");
        String deleteId = scanner.nextLine();
        if (employeeStorage.deleteEmployeeByID(deleteId)) {
            System.out.println("Employee successfully deleted!");
        } else {
            System.out.println(
                    "Employee with ID " + deleteId + " not found."
            );
        }
    }

    private static void printInvalidCommand() {
        System.out.println("Invalid command. Please try again.");
    }
}