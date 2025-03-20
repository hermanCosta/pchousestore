package com.pchousestore.Controllers;

import com.pchousestore.DAO.OrderPaymentDAO;
import com.pchousestore.Model.OrderPayment;

public class OrderPaymentController {

    private final OrderPaymentDAO ORDER_PAYMENT_DAO = new OrderPaymentDAO();

    // Add a new order payment
    public long addOrderPayment(OrderPayment pOrderPayment) {
        return ORDER_PAYMENT_DAO.addOrderPaymentDAO(pOrderPayment);
    }
}
