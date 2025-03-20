package com.pchousestore.DAO;

import com.pchousestore.Model.Company;
import com.pchousestore.Utils.HibernateUtil;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class CompanyDAO {

    private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public List<Company> getAllCompaniesDAO() {
        List<Company> listCompanies = null;
        try (Session session = sessionFactory.openSession()) {
            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Company> criteriaQuery = builder.createQuery(Company.class);
            criteriaQuery.from(Company.class);
            listCompanies = session.createQuery(criteriaQuery).getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return listCompanies;
    }

    public Company getCompanyDAO(String name, String password) {
        Company company = null;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Query<Company> query = session.createQuery("FROM Company C WHERE C.name = :name AND C.password = :password", Company.class);
            query.setParameter("name", name);
            query.setParameter("password", password);
            company = query.uniqueResult();
            transaction.commit();
        } catch (HibernateException e) {
            System.out.println("CompanyDAO: " + e.getMessage());
        }
        return company;
    }
}
