package com.pchousestore.Controllers;

import com.pchousestore.DAO.CompanyDAO;
import com.pchousestore.Model.Company;
import java.util.List;

public class CompanyController {
    private final CompanyDAO companyDAO = new CompanyDAO();

    // Retrieve all companies
    public List<Company> getAllCompanies() {
        return companyDAO.getAllCompaniesDAO();
    }

    // Retrieve a specific company by name and password
    public Company getCompany(String name, String password) {
        return companyDAO.getCompanyDAO(name, password);
    }
}
