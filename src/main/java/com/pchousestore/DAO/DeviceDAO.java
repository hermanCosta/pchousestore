package com.pchousestore.DAO;

import com.pchousestore.Model.Device;
import com.pchousestore.Utils.HibernateUtil;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class DeviceDAO {

    private final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public List<Device> getAllDeviceDAO() {
        List<Device> listDevice = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<Device> query = session.createQuery("FROM Device", Device.class);
            listDevice = query.getResultList();
        } catch (HibernateException e) {
            System.err.println("Error retrieving all devices: " + e.getMessage());
            e.printStackTrace();
        }
        return listDevice;
    }

    public long addDeviceDAO(Device device) {
        long idDeviceAdded = 0;
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            idDeviceAdded = (long) session.save(device);
            transaction.commit();
        } catch (HibernateException e) {
            System.err.println("Error adding device: " + e.getMessage());
            e.printStackTrace();
        }
        return idDeviceAdded;
    }

    public Device searchDeviceBySerialNumber(String serialNumber) {
        Device deviceItem = null;
        try (Session session = sessionFactory.openSession()) {
            Query<Device> query = session.createQuery("FROM Device D WHERE D.serialNumber = :serialNumber", Device.class)
                    .setParameter("serialNumber", serialNumber);
            deviceItem = query.uniqueResult();
        } catch (HibernateException e) {
            System.err.println("Error searching device by serial number: " + e.getMessage());
            e.printStackTrace();
        }
        return deviceItem;
    }

    public List<String> searchBrandDAO(String search) {
        List<String> listBrand = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<String> query = session.createQuery("SELECT DISTINCT D.brand FROM Device D WHERE D.brand LIKE :search", String.class)
                    .setParameter("search", "%" + search + "%");
            listBrand = query.getResultList();
        } catch (HibernateException e) {
            System.err.println("Error searching brands: " + e.getMessage());
            e.printStackTrace();
        }
        return listBrand;
    }

    public List<String> searchModelDAO(String brand, String model) {
        List<String> listModel = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<String> query = session.createQuery(
                    "SELECT DISTINCT D.model FROM Device D WHERE D.brand = :brand AND D.model LIKE :model", String.class)
                    .setParameter("brand", brand)
                    .setParameter("model", "%" + model + "%");
            listModel = query.getResultList();
        } catch (HibernateException e) {
            System.err.println("Error searching models: " + e.getMessage());
            e.printStackTrace();
        }
        return listModel;
    }

    public List<String> searchSerialNumberDAO(String brand, String serialNumber) {
        List<String> listSerialNumber = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Query<String> query = session.createQuery(
                    "SELECT DISTINCT D.serialNumber FROM Device D WHERE D.brand = :brand AND D.serialNumber LIKE :serialNumber", String.class)
                    .setParameter("brand", brand)
                    .setParameter("serialNumber", "%" + serialNumber + "%");
            listSerialNumber = query.getResultList();
        } catch (HibernateException e) {
            System.err.println("Error searching serial numbers: " + e.getMessage());
            e.printStackTrace();
        }
        return listSerialNumber;
    }
}
