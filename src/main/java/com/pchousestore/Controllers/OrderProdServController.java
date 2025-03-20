package com.pchousestore.Controllers;

import com.pchousestore.DAO.OrderProdServDAO;
import com.pchousestore.Model.OrderModel;
import com.pchousestore.Model.OrderProdServ;
import java.util.List;

public class OrderProdServController {

    private final OrderProdServDAO ORDER_PROD_SERV_DAO = new OrderProdServDAO();

    // Add a new order product/service
    public long addOrderProdServ(OrderProdServ pOrderProdServ) {
        return ORDER_PROD_SERV_DAO.addOrderProdServDAO(pOrderProdServ);
    }

    // Get all products/services for a specific order
    public List<OrderProdServ> getOrderProdServ(OrderModel pOrder) {
        return ORDER_PROD_SERV_DAO.getOrderProdServDAO(pOrder);
    }

    // Delete an order product/service
    public long deleteOrderProdServ(long pIdOrderProdServ) {
        return ORDER_PROD_SERV_DAO.deleteOrderProdServDAO(pIdOrderProdServ);
    }
}
