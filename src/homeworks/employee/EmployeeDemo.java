package homeworks.employee;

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
            try {
                String input = scanner.nextLine();
                Command command = Command.fromCode(input);

                if (command == null) {
                    System.out.println("Invalid Command. Please enter a valid option.");
                    continue;
                }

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

                    case SEARCH_BY_MIN_SALARY:
                        searchByMinSalary(scanner, employeeStorage);
                        break;

                    case DELETE_BY_ID:
                        deleteByID(scanner, employeeStorage);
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

                    case COUNT_EMPLOYEES_BY_COMPANY:
                        countEmployeesByCompany(scanner, employeeStorage, companyStorage);
                        break;

                    case TOTAL_SALARY_BY_COMPANY:
                        totalSalaryByCompany(scanner, employeeStorage, companyStorage);
                        break;

                    case HIGHEST_PAID_EMPLOYEE:
                        highestPaidEmployee(employeeStorage);
                        break;

                    case DELETE_COMPANY:
                        deleteCompany(scanner, companyStorage, employeeStorage);
                        break;
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }

    public static void printMenu() {
        for (Command command : Command.values()) {
            System.out.println("Input " + command.getCode() + " for " + command.getDescription());
        }
    }

    private static void init(EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        Company c1 = new Company("C001", "TechCorp", "Software", "USA");
        Company c2 = new Company("C002", "DataSystems", "Analytics", "Germany");
        Company c3 = new Company("C003", "InnoWorks", "Hardware", "Japan");

        companyStorage.add(c1);
        companyStorage.add(c2);
        companyStorage.add(c3);

        Employee e1 = new Employee("Alice", "Smith", "E001", 75000.0, c1, "Developer");
        Employee e2 = new Employee("Bob", "Johnson", "E002", 92000.0, c1, "Team Lead");
        Employee e3 = new Employee("Charlie", "Brown", "E003", 64000.0, c2, "Analyst");
        Employee e4 = new Employee("Diana", "Prince", "E004", 110000.0, c3, "Engineer");

        employeeStorage.add(e1);
        employeeStorage.add(e2);
        employeeStorage.add(e3);
        employeeStorage.add(e4);
    }

    public static void addEmployee(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.println("Input employee ID: ");
        String employeeID = scanner.nextLine().trim();
        if (employeeStorage.getById(employeeID) != null) {
            System.out.println("Employee with ID " + employeeID + " already exists.");
            return;
        }

        System.out.println("Input employee name: ");
        String name = scanner.nextLine().trim();

        System.out.println("Input employee surname: ");
        String surname = scanner.nextLine().trim();

        double salary;
        try {
            System.out.println("Input employee salary: ");
            salary = Double.parseDouble(scanner.nextLine().trim());
            if (salary < 0) {
                System.out.println("Salary cannot be negative. Employee was not added.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary format. Please enter a valid number. Employee was not added.");
            return;
        }

        System.out.println("Input employee position: ");
        String position = scanner.nextLine().trim();

        System.out.println("Input company ID: ");
        String companyId = scanner.nextLine().trim();

        Company company = companyStorage.getById(companyId);
        if (company != null) {
            Employee employee = new Employee(name, surname, employeeID, salary, company, position);
            employeeStorage.add(employee);
            System.out.println("Employee successfully added!");
        } else {
            System.out.println("Company with ID " + companyId + " not found. Please add the company first.");
        }
    }

    public static void printEmployees(EmployeeStorage storage) {
        storage.printAll();
    }

    public static void searchByID(Scanner scanner, EmployeeStorage storage) {
        System.out.println("Input employee ID:");
        String searchID = scanner.nextLine().trim();

        Employee foundEmployee = storage.getById(searchID);
        if (foundEmployee != null) {
            System.out.println("Employee found:\n" + foundEmployee);
        } else {
            System.out.println("Employee with ID: " + searchID + " not found.");
        }
    }

    public static void searchByCompany(Scanner scanner, EmployeeStorage storage) {
        System.out.println("Input company name:");
        String searchCompany = scanner.nextLine().trim();
        storage.printByCompanyName(searchCompany);
    }

    public static void searchByMinSalary(Scanner scanner, EmployeeStorage storage) {
        try {
            System.out.println("Input minimum salary:");
            double minSalary = Double.parseDouble(scanner.nextLine().trim());
            if (minSalary < 0) {
                System.out.println("Minimum salary cannot be negative.");
                return;
            }
            storage.searchByMinSalary(minSalary);
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary format. Please enter a valid number.");
        }
    }

    public static void deleteByID(Scanner scanner, EmployeeStorage storage) {
        System.out.println("Input employee ID to delete:");
        String deleteID = scanner.nextLine().trim();
        storage.deleteByID(deleteID);
    }

    public static void addCompany(Scanner scanner, CompanyStorage storage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        if (storage.getById(companyId) != null) {
            System.out.println("Company with ID " + companyId + " already exists.");
            return;
        }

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

    public static void searchCompanyByID(Scanner scanner, CompanyStorage storage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = storage.getById(companyId);
        if (company != null) {
            System.out.println("Company found:\n" + company);
        } else {
            System.out.println("Company not found.");
        }
    }

    public static void printEmployeesByCompanyID(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = companyStorage.getById(companyId);
        if (company != null) {
            System.out.println("Company: " + company.getName());
            System.out.println("Employees:");
            employeeStorage.printByCompanyId(companyId);
        } else {
            System.out.println("Company not found.");
        }
    }

    public static void changeEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);
        if (employee != null) {
            String currentCompName = (employee.getCompany() != null) ? employee.getCompany().getName() : "None";
            System.out.println("Current company: " + currentCompName);

            System.out.println("Enter new company ID:");
            String newCompanyId = scanner.nextLine().trim();
            Company newCompany = companyStorage.getById(newCompanyId);

            if (newCompany != null) {
                employee.setCompany(newCompany);
                System.out.println("Employee company successfully changed! New company: " + newCompany.getName());
            } else {
                System.out.println("Company not found. Employee's company remains unchanged.");
            }
        } else {
            System.out.println("Employee not found.");
        }
    }

    public static void printEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine().trim();
        Employee employee = employeeStorage.getById(employeeId);
        if (employee != null) {
            System.out.println("Employee: " + employee.getName() + " " + employee.getSurname());
            if (employee.getCompany() != null) {
                System.out.println("Company information:\n" + employee.getCompany());
            } else {
                System.out.println("Company information: None");
            }
        } else {
            System.out.println("Employee not found.");
        }
    }

    public static void countEmployeesByCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = companyStorage.getById(companyId);
        if (company != null) {
            int count = employeeStorage.countEmployeesByCompanyId(companyId);
            System.out.println("Company: " + company.getName());
            System.out.println("Employees count: " + count);
        } else {
            System.out.println("Company not found.");
        }
    }

    public static void totalSalaryByCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine().trim();
        Company company = companyStorage.getById(companyId);
        if (company != null) {
            double total = employeeStorage.calculateTotalSalaryByCompanyId(companyId);
            System.out.println("Company: " + company.getName());
            System.out.println("Total salary: " + total);
        } else {
            System.out.println("Company not found.");
        }
    }

    public static void highestPaidEmployee(EmployeeStorage employeeStorage) {
        Employee highest = employeeStorage.findHighestPaidEmployee();
        if (highest != null) {
            System.out.println("Highest paid employee:\n" + highest);
        } else {
            System.out.println("No employees found in the system.");
        }
    }

    public static void deleteCompany(Scanner scanner, CompanyStorage companyStorage, EmployeeStorage employeeStorage) {
        System.out.println("Enter company ID to delete:");
        String companyId = scanner.nextLine().trim();
        Company company = companyStorage.getById(companyId);

        if (company == null) {
            System.out.println("Company not found.");
            return;
        }

        int empCount = employeeStorage.countEmployeesByCompanyId(companyId);
        if (empCount > 0) {
            System.out.println("Cannot delete company. Company has " + empCount + " employees.");
        } else {
            companyStorage.deleteByID(companyId);
        }
    }
}