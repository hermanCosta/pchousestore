package com.pchousestore.DAO;

import com.pchousestore.Model.Fault;
import com.pchousestore.Utils.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class FaultDAO {
    private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public List<Fault> getAllFaultDAO() {
        List<Fault> listFault = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<Fault> query = session.createQuery("FROM Fault", Fault.class);
            listFault = query.getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return listFault;
    }

    public long addFaultDAO(Fault fault) {
        long idFaultAdded = 0;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            idFaultAdded = (long) session.save(fault);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return idFaultAdded;
    }

    public boolean updateFaultDAO(Fault fault) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.update(fault);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return true;
    }

    public boolean deleteFaultDAO(Fault fault) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.delete(fault);
            transaction.commit();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return true;
    }

    public List<Fault> searchFaultDAO(String search) {
        List<Fault> listFault = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<Fault> query = session.createQuery("FROM Fault F WHERE F.description LIKE :search", Fault.class)
                    .setParameter("search", "%" + search + "%");
            listFault = query.getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return listFault;
    }

    public Fault getItemFaultDAO(long idFault) {
        Fault fault = null;
        try (Session session = sessionFactory.openSession()) {
            fault = session.get(Fault.class, idFault);
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return fault;
    }

    public List<Fault> orderSearchFaultDAO(String search) {
        List<Fault> listFault = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<Fault> query = session.createQuery("FROM Fault F WHERE F.description LIKE :search", Fault.class)
                    .setParameter("search", "%" + search + "%")
                    .setMaxResults(5);
            listFault = query.getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return listFault;
    }

    public long checkExistFaultDAO(String search) {
        long idExistFault = 0;
        try (Session session = sessionFactory.openSession()) {
            Query<Long> query = session.createQuery("SELECT F.idFault FROM Fault F WHERE F.description = :search", Long.class)
                    .setParameter("search", search);
            idExistFault = query.uniqueResult();
        } catch (HibernateException e) {
            e.printStackTrace();
        }
        return idExistFault;
    }
}
