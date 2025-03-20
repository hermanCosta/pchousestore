package com.pchousestore.Controllers;

import com.pchousestore.DAO.DepositDAO;
import com.pchousestore.Model.Deposit;
import com.pchousestore.Model.OrderModel;
import java.util.List;

public class DepositController {

    private final DepositDAO DEPOSIT_DAO = new DepositDAO();

    // Adiciona um novo depósito e retorna o ID gerado
    public long addDeposit(Deposit pDeposit) {
        return DEPOSIT_DAO.addDepositDAO(pDeposit);
    }

    // Retorna a lista de depósitos associados a um pedido específico
    public List<Deposit> getOrderDeposit(OrderModel pOrder) {
        return DEPOSIT_DAO.getOrderDepositDAO(pOrder);
    }
}
