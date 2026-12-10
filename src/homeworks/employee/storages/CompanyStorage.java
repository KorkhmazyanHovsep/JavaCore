package homeworks.employee.storages;

import homeworks.employee.exceptions.CompanyNotFoundException;
import homeworks.employee.models.Company;

import java.util.LinkedHashMap;
import java.util.Map;

public class CompanyStorage {
    private final Map<String, Company> companies = new LinkedHashMap<>();

    public void add(Company company) {
        if (company == null || company.getCompanyID() == null) {
            return;
        }
        companies.put(company.getCompanyID(), company);
    }

    public void printAll() {
        if (companies.isEmpty()) {
            System.out.println("No companies found.");
            return;
        }
        for (Company company : companies.values()) {
            System.out.println(company);
        }
    }

    public Company getById(String id) throws CompanyNotFoundException {
        if (id == null || !companies.containsKey(id)) {
            throw new CompanyNotFoundException("Company with ID " + id + " not found.");
        }
        return companies.get(id);
    }

    public void deleteByID(String id) throws CompanyNotFoundException {
        if (id == null || companies.remove(id) == null) {
            throw new CompanyNotFoundException("Company with ID " + id + " not found.");
        }
        System.out.println("Company with ID " + id + " successfully deleted.");
    }
}