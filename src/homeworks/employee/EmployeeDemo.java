package homeworks.employee;

import homeworks.employee.enums.Commands;
import homeworks.employee.enums.Department;
import homeworks.employee.enums.EmployeeStatus;
import homeworks.employee.exceptions.CompanyNotFoundException;
import homeworks.employee.exceptions.DuplicateEmployeeException;
import homeworks.employee.exceptions.EmployeeAlreadyFiredException;
import homeworks.employee.exceptions.EmployeeNotFoundException;
import homeworks.employee.exceptions.InvalidSalaryException;
import homeworks.employee.models.Company;
import homeworks.employee.models.Employee;
import homeworks.employee.storages.CompanyStorage;
import homeworks.employee.storages.EmployeeStorage;

import java.util.Scanner;

public class EmployeeDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();
        init(employeeStorage, companyStorage);
        boolean isRun = true;

        while (isRun) {
            printMenu();
            String input = scanner.nextLine().trim();
            Commands command = Commands.fromCode(input);

            if (command == null) {
                System.out.println("Invalid Command");
                continue;
            }

            try {
                switch (command) {
                    case EXIT:
                        isRun = false;
                        System.out.println("Program Finished");
                        break;

                    case ADD_EMPLOYEE:
                        addEmployee(scanner, employeeStorage, companyStorage);
                        break;

                    case PRINT_EMPLOYEES:
                        printEmployees(employeeStorage);
                        break;

                    case SEARCH_BY_ID:
                        searchByID(scanner, employeeStorage);
                        break;

                    case SEARCH_BY_COMPANY:
                        searchByCompany(scanner, employeeStorage);
                        break;

                    case ADD_COMPANY:
                        addCompany(scanner, companyStorage);
                        break;

                    case PRINT_COMPANIES:
                        printCompanies(companyStorage);
                        break;

                    case SEARCH_COMPANY_BY_ID:
                        searchCompanyByID(scanner, companyStorage);
                        break;

                    case PRINT_EMPLOYEES_BY_COMPANY_ID:
                        printEmployeesByCompanyID(scanner, employeeStorage, companyStorage);
                        break;

                    case CHANGE_EMPLOYEE_COMPANY:
                        changeEmployeeCompany(scanner, employeeStorage, companyStorage);
                        break;

                    case PRINT_EMPLOYEE_COMPANY:
                        printEmployeeCompany(scanner, employeeStorage);
                        break;

                    case CHANGE_EMPLOYEE_STATUS:
                        changeEmployeeStatus(scanner, employeeStorage);
                        break;

                    case SEARCH_EMPLOYEES_BY_STATUS:
                        searchEmployeesByStatus(scanner, employeeStorage);
                        break;

                    case SEARCH_EMPLOYEES_BY_DEPARTMENT:
                        searchEmployeesByDepartment(scanner, employeeStorage);
                        break;

                    case CHANGE_EMPLOYEE_SALARY:
                        changeEmployeeSalary(scanner, employeeStorage);
                        break;

                    case PRINT_AVAILABLE_STATUSES:
                        printAvailableStatuses();
                        break;

                    case PRINT_AVAILABLE_DEPARTMENTS:
                        printAvailableDepartments();
                        break;
                }
            } catch (EmployeeNotFoundException | CompanyNotFoundException |
                     DuplicateEmployeeException | EmployeeAlreadyFiredException |
                     InvalidSalaryException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                String msg = e.getMessage() != null ? e.getMessage() : "Invalid enum or argument value.";
                System.out.println("Error: " + msg);
            } catch (Exception e) {
                String msg = e.getMessage() != null ? e.getMessage() : e.toString();
                System.out.println("Error: " + msg);
            }
        }
        scanner.close();
    }

    public static void printMenu() {
        System.out.println("========== EMPLOYEE MANAGEMENT ==========");
        for (Commands command : Commands.values()) {
            System.out.println(command.getCode() + "  - " + command.getLabel());
        }
        System.out.println("=========================================");
    }

    private static void init(EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        try {
            Company c1 = new Company("C001", "TechCorp", "Software", "USA");
            Company c2 = new Company("C002", "DataSystems", "Analytics", "Germany");
            Company c3 = new Company("C003", "InnoWorks", "Hardware", "Japan");

            companyStorage.add(c1);
            companyStorage.add(c2);
            companyStorage.add(c3);

            Employee e1 = new Employee("Aram", "Petrosyan", "A0001", 350000.0, c1, "Developer", Department.ENGINEERING);
            Employee e2 = new Employee("Anna", "Sargsyan", "A0003", 420000.0, c1, "Engineer", Department.ENGINEERING);
            Employee e3 = new Employee("Mariam", "Hakobyan", "A0004", 290000.0, c2, "Manager", Department.SALES);
            Employee e4 = new Employee("David", "Grigoryan", "A0007", 500000.0, c3, "Architect", Department.ENGINEERING);

            employeeStorage.add(e1);
            employeeStorage.add(e2);
            employeeStorage.add(e3);
            employeeStorage.add(e4);
        } catch (DuplicateEmployeeException | InvalidSalaryException e) {
            System.out.println("Initialization error: " + e.getMessage());
        }
    }

    public static void addEmployee(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage)
            throws CompanyNotFoundException, DuplicateEmployeeException {
        try {
            System.out.println("Enter employee ID:");
            String employeeID = scanner.nextLine().trim();

            System.out.println("Enter company ID:");
            String companyId = scanner.nextLine().trim();
            Company company = companyStorage.getById(companyId);

            System.out.println("Enter employee name:");
            String name = scanner.nextLine().trim();

            System.out.println("Enter employee surname:");
            String surname = scanner.nextLine().trim();

            System.out.println("Enter employee salary:");
            double salary;
            try {
                salary = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                throw new InvalidSalaryException("Salary must be greater than 0.");
            }

            System.out.println("Enter employee position:");
            String position = scanner.nextLine().trim();

            System.out.println("Enter department:");
            Department department = Department.valueOf(scanner.nextLine().trim().toUpperCase());

            Employee employee = new Employee(name, surname, employeeID, salary, company, position, department);
            employeeStorage.add(employee);
            System.out.println("Employee successfully added!");
        } finally {
            System.out.println("Operation finished.");
        }
    }

    public static void printEmployees(EmployeeStorage storage) {
        storage.printAll();
    }

    public static void searchByID(Scanner scanner, EmployeeStorage storage) throws EmployeeNotFoundException {
        System.out.println("Enter employee ID:");
        String searchID = scanner.nextLine().trim();
        Employee foundEmployee = storage.getById(searchID);
        System.out.println("Employee found:\n" + foundEmployee);
    }

    public static void searchByCompany(Scanner scanner, EmployeeStorage storage) {
        System.out.println("Enter company name:");
        String searchCompany = scanner.nextLine().trim();
        storage.printByCompanyName(searchCompany);
    }

    public static void addCompany(Scanner scanner, CompanyStorage storage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();

        System.out.println("Enter company name:");
        String name = scanner.nextLine().trim();

        System.out.println("Enter industry:");
        String industry = scanner.nextLine().trim();

        System.out.println("Enter country:");
        String country = scanner.nextLine().trim();

        Company company = new Company(companyId, name, industry, country);
        storage.add(company);
        System.out.println("Company successfully added!");
    }

    public static void printCompanies(CompanyStorage storage) {
        storage.printAll();
    }

    public static void searchCompanyByID(Scanner scanner, CompanyStorage storage) throws CompanyNotFoundException {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = storage.getById(companyId);
        System.out.println("Company found:\n" + company);
    }

    public static void printEmployeesByCompanyID(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage)
            throws CompanyNotFoundException {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = companyStorage.getById(companyId);
        System.out.println("Company: " + company.getName());
        System.out.println("Employees:");
        employeeStorage.printByCompanyId(companyId);
    }

    public static void changeEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage)
            throws EmployeeNotFoundException, CompanyNotFoundException {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);

        System.out.println("Enter new company ID:");
        String newCompanyId = scanner.nextLine().trim();
        Company newCompany = companyStorage.getById(newCompanyId);

        employee.setCompany(newCompany);
        System.out.println("Employee company successfully changed! New company: " + newCompany.getName());
    }

    public static void printEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage) throws EmployeeNotFoundException {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);
        System.out.println("Employee: " + employee.getName() + " " + employee.getSurname());
        if (employee.getCompany() != null) {
            System.out.println("Company information:\n" + employee.getCompany());
        } else {
            System.out.println("Company information: None");
        }
    }

    public static void changeEmployeeStatus(Scanner scanner, EmployeeStorage employeeStorage)
            throws EmployeeNotFoundException, EmployeeAlreadyFiredException {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);

        System.out.println("Current status: " + employee.getStatus());
        System.out.println("Enter new status:");
        String statusInput = scanner.nextLine().trim().toUpperCase();

        try {
            EmployeeStatus newStatus = EmployeeStatus.valueOf(statusInput);
            employee.setStatus(newStatus);
            System.out.println("Employee status successfully updated.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid status '" + statusInput + "'.");
        }
    }

    public static void searchEmployeesByStatus(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.println("Enter status:");
        String statusInput = scanner.nextLine().trim().toUpperCase();
        try {
            EmployeeStatus status = EmployeeStatus.valueOf(statusInput);
            employeeStorage.printByStatus(status);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid status '" + statusInput + "'.");
        }
    }

    public static void searchEmployeesByDepartment(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.println("Enter department:");
        String deptInput = scanner.nextLine().trim().toUpperCase();
        try {
            Department department = Department.valueOf(deptInput);
            employeeStorage.printByDepartment(department);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid department '" + deptInput + "'.");
        }
    }

    public static void changeEmployeeSalary(Scanner scanner, EmployeeStorage employeeStorage)
            throws EmployeeNotFoundException {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);

        System.out.println("Current salary: " + employee.getSalary());
        System.out.println("Enter new salary:");
        double newSalary;
        try {
            newSalary = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidSalaryException("Salary must be greater than 0.");
        }

        employee.setSalary(newSalary);
        System.out.println("Salary successfully updated.");
    }

    public static void printAvailableStatuses() {
        System.out.println("Available statuses:");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    public static void printAvailableDepartments() {
        System.out.println("Available departments:");
        for (Department department : Department.values()) {
            System.out.println(department + " - " + department.getDescription());
        }
    }
}