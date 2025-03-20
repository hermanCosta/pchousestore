package com.pchousestore.Controllers;

import com.pchousestore.DAO.OrderFaultDAO;
import com.pchousestore.Model.OrderFault;
import com.pchousestore.Model.OrderModel;
import java.util.List;

public class OrderFaultController {

    private final OrderFaultDAO ORDER_FAULT_DAO = new OrderFaultDAO();

    // Add a new order fault
    public long addOrderFault(OrderFault pOrderFault) {
        return ORDER_FAULT_DAO.addOrderFaultDAO(pOrderFault);
    }

    // Retrieve order faults for a specific order
    public List<OrderFault> getOrderFaults(OrderModel pOrder) {
        return ORDER_FAULT_DAO.getOrderFaultDAO(pOrder);
    }

    // Update an existing order fault
    public boolean updateOrderFault(OrderFault pOrderFault) {
        return ORDER_FAULT_DAO.updateOrderFaultDAO(pOrderFault);
    }

    // Delete an order fault by ID
    public long deleteOrderFault(long pIdOrderFault) {
        return ORDER_FAULT_DAO.deleteOrderFaultDAO(pIdOrderFault);
    }
}
