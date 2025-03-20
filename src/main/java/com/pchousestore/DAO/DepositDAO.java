package com.pchousestore.DAO;

import com.pchousestore.Model.Deposit;
import com.pchousestore.Model.OrderModel;
import com.pchousestore.Utils.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class DepositDAO {

    private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public long addDepositDAO(Deposit deposit) {
        long idDepositAdded = 0;

        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            idDepositAdded = (long) session.save(deposit);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }

        return idDepositAdded;
    }

    public List<Deposit> getOrderDepositDAO(OrderModel order) {
        List<Deposit> orderDeposits = null;
        
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Query query = session.createQuery("FROM Deposit D WHERE D.order = :order")
                    .setParameter("order", order);
            orderDeposits = query.getResultList();
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }

        return orderDeposits;
    }
}
