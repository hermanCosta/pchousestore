package com.pchousestore.DAO;

import com.pchousestore.Model.Employee;
import com.pchousestore.Model.Person;
import com.pchousestore.Utils.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeeDAO {

    private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public List<Employee> getAllEmployeeDAO() {
        List<Employee> listEmployee = null;
        try (Session session = sessionFactory.openSession()) {
            Query<Employee> query = session.createQuery("FROM Employee", Employee.class);
            listEmployee = query.getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return listEmployee;
    }

    public long addEmployeeDAO(Employee employee) {
        long idEmployeeAdded = 0;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            idEmployeeAdded = (long) session.save(employee);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return idEmployeeAdded;
    }

    public boolean updateEmployeeDAO(Employee employee) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.update(employee);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return true;
    }

    public boolean deleteEmployeeDAO(long employeeId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Employee employee = session.find(Employee.class, employeeId);
            if (employee != null) {
                session.delete(employee);
            }
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return true;
    }

    public Employee getEmployeeDAO(Person person) {
        Employee employee = null;
        try (Session session = sessionFactory.openSession()) {
            Query<Employee> query = session.createQuery("FROM Employee E WHERE E.person = :person", Employee.class)
                    .setParameter("person", person);
            employee = query.uniqueResult();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return employee;
    }

    public Employee getItemEmployeeDAO(long employeeId) {
        Employee employee = null;
        try (Session session = sessionFactory.openSession()) {
            employee = session.get(Employee.class, employeeId);
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return employee;
    }

    public Employee getEmployeeByPasswordDAO(String password) {
        Employee employee = null;
        try (Session session = sessionFactory.openSession()) {
            Query<Employee> query = session.createQuery("FROM Employee E WHERE E.password = :password", Employee.class)
                    .setParameter("password", password);
            employee = query.uniqueResult();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return employee;
    }

    public Employee searchEmployeeByContactNoDAO(String contactNo) {
        Employee employee = null;
        try (Session session = sessionFactory.openSession()) {
            Query<Employee> query = session.createQuery("FROM Employee E WHERE E.person.idPerson = " +
                    "(SELECT DISTINCT P.idPerson FROM Person P WHERE P.contactNo = :contactNo)", Employee.class)
                    .setParameter("contactNo", contactNo);
            employee = query.uniqueResult();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return employee;
    }
}
