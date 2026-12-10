package homeworks.employee.storages;

import homeworks.employee.enums.Department;
import homeworks.employee.enums.EmployeeStatus;
import homeworks.employee.exceptions.DuplicateEmployeeException;
import homeworks.employee.exceptions.EmployeeNotFoundException;
import homeworks.employee.models.Employee;

import java.util.LinkedHashMap;
import java.util.Map;

public class EmployeeStorage {
    private final Map<String, Employee> employees = new LinkedHashMap<>();

    public void add(Employee employee) throws DuplicateEmployeeException {
        if (employee == null || employee.getEmployeeID() == null) {
            return;
        }
        if (employees.containsKey(employee.getEmployeeID())) {
            throw new DuplicateEmployeeException(
                    "Employee with ID " + employee.getEmployeeID() + " already exists."
            );
        }
        employees.put(employee.getEmployeeID(), employee);
    }

    public void printAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee employee : employees.values()) {
            System.out.println("Employee ID: " + employee.getEmployeeID() +
                    "\nName: " + employee.getName() + " " + employee.getSurname() +
                    "\nSalary: " + employee.getSalary() +
                    "\nPosition: " + employee.getPosition() +
                    "\nStatus: " + employee.getStatus() +
                    "\nDepartment: " + employee.getDepartment() +
                    "\nCompany: " + (employee.getCompany() != null ? employee.getCompany().getName() : "None") + "\n");
        }
    }

    public Employee getById(String employeeID) throws EmployeeNotFoundException {
        if (employeeID == null || !employees.containsKey(employeeID)) {
            throw new EmployeeNotFoundException("Employee with ID " + employeeID + " not found.");
        }
        return employees.get(employeeID);
    }

    public void printByCompanyName(String companyName) {
        boolean found = false;
        System.out.println("Employees:");
        for (Employee employee : employees.values()) {
            if (employee.getCompany() != null && employee.getCompany().getName() != null
                    && employee.getCompany().getName().equalsIgnoreCase(companyName)) {
                System.out.println(employee.getEmployeeID() + " - " + employee.getName() + " " + employee.getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company: " + companyName);
        }
    }

    public void printByCompanyId(String companyId) {
        boolean found = false;
        for (Employee employee : employees.values()) {
            if (employee.getCompany() != null && companyId != null
                    && companyId.equals(employee.getCompany().getCompanyID())) {
                System.out.println(employee.getEmployeeID() + " - " + employee.getName() + " " + employee.getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for this company ID.");
        }
    }

    public void printByStatus(EmployeeStatus status) {
        boolean found = false;
        for (Employee employee : employees.values()) {
            if (employee.getStatus() == status) {
                if (!found) {
                    System.out.println(status + " employees:");
                    found = true;
                }
                System.out.println(employee.getEmployeeID() + " - " + employee.getName() + " " + employee.getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found with status " + status + ".");
        }
    }

    public void printByDepartment(Department department) {
        boolean found = false;
        for (Employee employee : employees.values()) {
            if (employee.getDepartment() == department) {
                if (!found) {
                    System.out.println("Employees in " + department + ":");
                    found = true;
                }
                System.out.println(employee.getEmployeeID() + " - " + employee.getName() + " " + employee.getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found in department " + department + ".");
        }
    }

    public int countEmployeesByCompanyId(String companyId) {
        int count = 0;
        for (Employee employee : employees.values()) {
            if (employee.getCompany() != null && companyId != null
                    && companyId.equals(employee.getCompany().getCompanyID())) {
                count++;
            }
        }
        return count;
    }

    public double calculateTotalSalaryByCompanyId(String companyId) {
        double total = 0;
        for (Employee employee : employees.values()) {
            if (employee.getCompany() != null && companyId != null
                    && companyId.equals(employee.getCompany().getCompanyID())) {
                total += employee.getSalary();
            }
        }
        return total;
    }

    public Employee findHighestPaidEmployee() {
        Employee highest = null;
        for (Employee employee : employees.values()) {
            if (highest == null || employee.getSalary() > highest.getSalary()) {
                highest = employee;
            }
        }
        return highest;
    }

    public void searchByMinSalary(double minSalary) {
        boolean found = false;
        for (Employee employee : employees.values()) {
            if (employee.getSalary() >= minSalary) {
                System.out.println(employee);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found with salary >= " + minSalary);
        }
    }

    public void deleteByID(String employeeID) throws EmployeeNotFoundException {
        if (employeeID == null || employees.remove(employeeID) == null) {
            throw new EmployeeNotFoundException("Employee with ID " + employeeID + " not found.");
        }
        System.out.println("Employee with ID " + employeeID + " successfully deleted.");
    }
}