package com.pchousestore.Controllers;

import com.pchousestore.DAO.CustomerDAO;
import com.pchousestore.Model.Company;
import com.pchousestore.Model.Customer;
import com.pchousestore.Model.Person;
import java.util.List;

public class CustomerController {

    private final CustomerDAO customerDAO = new CustomerDAO();

    public List<Customer> getAllCustomers(Company company) {
        return customerDAO.getAllCustomerDAO(company);
    }

    public long addCustomer(Customer customer) {
        return customerDAO.addCustomerDAO(customer);
    }

    public boolean updateCustomer(Customer customer) {
        return customerDAO.updateCustomerDAO(customer);
    }

    public boolean deleteCustomer(long customerId) {
        return customerDAO.deleteCustomerDAO(customerId);
    }

    public Customer getCustomer(Person person) {
        return customerDAO.getCustomerDAO(person);
    }
    
    public Customer getCustomerById(long customerId) {
        return customerDAO.getItemCustomerDAO(customerId);
    }
    
    public Customer searchCustomerByContactNo(String contactNo) {
        return customerDAO.searchCustomerByContactNoDAO(contactNo);
    }
}
