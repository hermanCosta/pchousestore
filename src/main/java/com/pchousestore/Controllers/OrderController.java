package com.pchousestore.Controllers;

import com.pchousestore.DAO.OrderDAO;
import com.pchousestore.Model.Company;
import com.pchousestore.Model.OrderModel;
import java.util.List;

public class OrderController {

    private final OrderDAO ORDER_DAO = new OrderDAO();

    // Retrieve the ID of the last order
    public long getLastOrderId() {
        return ORDER_DAO.getLastOrderIdDAO();
    }

    // Add a new order to the database
    public long addOrder(OrderModel pOrder) {
        return ORDER_DAO.addOrderDAO(pOrder);
    }

    // Get order details by ID
    public OrderModel getItemOrder(long pIdOrder) {
        return ORDER_DAO.getItemOrderDAO(pIdOrder);
    }

    // Retrieve all orders for a specific company
    public List<OrderModel> getAllOrders(Company pCompany) {
        return ORDER_DAO.getAllOrderDAO(pCompany);
    }

    // Search orders for a specific company based on a search term
    public List<OrderModel> searchOrder(Company pCompany, String pSearch) {
        return ORDER_DAO.searchOrderDAO(pCompany, pSearch);
    }

    // Update an existing order
    public boolean updateOrder(OrderModel pOrderModel) {
        return ORDER_DAO.updateOrderDAO(pOrderModel);
    }
}
