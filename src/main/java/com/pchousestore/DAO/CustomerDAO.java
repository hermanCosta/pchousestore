package com.pchousestore.DAO;

import com.pchousestore.Model.Company;
import com.pchousestore.Model.Customer;
import com.pchousestore.Model.Person;
import com.pchousestore.Utils.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CustomerDAO {

    private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public List<Customer> getAllCustomerDAO(Company company) {
        List<Customer> customers = null;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Query query = session.createQuery("FROM Customer C WHERE C.company = :company ORDER BY C.person ASC")
                    .setParameter("company", company);
            customers = query.setMaxResults(14).getResultList();
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return customers;
    }

    public long addCustomerDAO(Customer customer) {
        long idCustomer = 0;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            idCustomer = (long) session.save(customer);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return idCustomer;
    }

    public boolean updateCustomerDAO(Customer customer) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            if (session.contains(customer)) {
                session.update(customer);
                transaction.commit();
                return true;
            }
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteCustomerDAO(long customerId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Customer customer = session.find(Customer.class, customerId);
            if (customer != null) {
                session.delete(customer);
                transaction.commit();
                return true;
            }
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Customer getCustomerDAO(Person person) {
        Customer customer = null;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Query query = session.createQuery("FROM Customer C WHERE C.person = :person")
                    .setParameter("person", person);
            customer = (Customer) query.uniqueResult();
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return customer;
    }

    public Customer getItemCustomerDAO(long customerId) {
        Customer customer = null;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            customer = session.get(Customer.class, customerId);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return customer;
    }

    public Customer searchCustomerByContactNoDAO(String contactNo) {
        Customer customer = null;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Query query = session.createQuery("FROM Customer C WHERE C.person.idPerson = (SELECT DISTINCT P.idPerson FROM Person P WHERE P.contactNo = :contactNo)")
                    .setParameter("contactNo", contactNo);
            customer = (Customer) query.uniqueResult();
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return customer;
    }
}
