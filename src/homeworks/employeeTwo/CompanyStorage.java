package homeworks.employeeTwo;

import homeworks.employeeTwo.exception.CompanyNotFoundException;

public class CompanyStorage {
    private Company[] companies = new Company[10];
    private int size;
    public void addCompany(Company company) {
        if (company == null) {
            return;
        }
        if (size == companies.length) {
            extend();
        }
        companies[size++] = company;
    }

    private void extend() {
        Company[] temp = new Company[companies.length + 10];
        for (int i = 0; i < size; i++) {
            temp[i] = companies[i];
        }
        companies = temp;
    }

    public Company getById(String companyId) throws CompanyNotFoundException {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(companyId)) {
                return companies[i];
            }
        }
        throw new CompanyNotFoundException("Company with ID " + companyId + " not found.");
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println("\n" + companies[i]);
            System.out.println("-------------------------");
        }
    }

    public void printCompanyEmployees(String companyId, EmployeeStorage employeeStorage) throws CompanyNotFoundException {
        Company company = getById(companyId);
        System.out.println("Employees of " + company.getName() + ":");
        employeeStorage.printEmployeesByCompanyId(companyId);
    }
}