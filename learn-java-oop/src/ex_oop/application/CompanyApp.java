package ex_oop.application;

import ex_oop.data.Company;

public class CompanyApp {
    static void main() {

        Company company = new Company();
        company.setName("mtohirin");

        Company.Employee employee = company.new Employee();
        employee.setName("Irin");

        System.out.println(employee.getName());
        System.out.println(employee.getCompany());

        Company company2 = new Company();
        company.setName("Belum Ada");

        Company.Employee employee2 = company.new Employee();
        employee2.setName("Budiono");

        System.out.println(employee2.getName());
        System.out.println(employee2.getCompany());
    }
}
