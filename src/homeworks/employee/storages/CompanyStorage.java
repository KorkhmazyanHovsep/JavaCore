package homeworks.employee.storages;

import homeworks.employee.exceptions.CompanyNotFoundException;
import homeworks.employee.models.Company;

public class CompanyStorage {
    private Company[] companies = new Company[10];
    private int size = 0;

    public void add(Company company) {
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
        System.arraycopy(companies, 0, temp, 0, size);
        companies = temp;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company getById(String id) throws CompanyNotFoundException {
        for (int i = 0; i < size; i++) {
            if (companies[i] != null && id != null && id.equals(companies[i].getCompanyID())) {
                return companies[i];
            }
        }
        throw new CompanyNotFoundException("Company with ID " + id + " not found.");
    }

    public void deleteByID(String id) throws CompanyNotFoundException {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (companies[i] != null && id != null && id.equals(companies[i].getCompanyID())) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new CompanyNotFoundException("Company with ID " + id + " not found.");
        }

        for (int i = index; i < size - 1; i++) {
            companies[i] = companies[i + 1];
        }
        companies[size - 1] = null;
        size--;
        System.out.println("Company with ID " + id + " successfully deleted.");
    }
}