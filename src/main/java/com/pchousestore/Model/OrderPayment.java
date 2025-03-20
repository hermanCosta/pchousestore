package com.pchousestore.Model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;

@Entity
@Table(name = "ORDER_PAYMENT")
public class OrderPayment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ORDER_PAYMENT")
    private long idOrderPayment;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ID_ORDER", referencedColumnName = "ID_ORDER")
    private OrderModel order;

    @Column(name = "PAY_METHOD")
    private String payMethod;

    @Column(name = "AMOUNT_DUE")
    private double amountDue;

    @Column(name = "AMOUNT_PAID")
    private double amountPaid;

    @Column(name = "CHANGE_DUE")
    private double changeDue;

    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    @Column(name = "DT_TRANSACTION")
    private Date dtTransaction;

    public OrderPayment() {
    }

    public OrderPayment(OrderModel order, String payMethod, double amountDue, double amountPaid, double changeDue, Date dtTransaction) {
        this.order = order;
        this.payMethod = payMethod;
        this.amountDue = amountDue;
        this.amountPaid = amountPaid;
        this.changeDue = changeDue;
        this.dtTransaction = dtTransaction;
    }

    public long getIdOrderPayment() {
        return idOrderPayment;
    }

    public void setIdOrderPayment(long idOrderPayment) {
        this.idOrderPayment = idOrderPayment;
    }

    public OrderModel getOrder() {
        return order;
    }

    public void setOrder(OrderModel order) {
        this.order = order;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public double getAmountDue() {
        return amountDue;
    }

    public void setAmountDue(double amountDue) {
        this.amountDue = amountDue;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public double getChangeDue() {
        return changeDue;
    }

    public void setChangeDue(double changeDue) {
        this.changeDue = changeDue;
    }

    public Date getDtTransaction() {
        return dtTransaction;
    }

    public void setDtTransaction(Date dtTransaction) {
        this.dtTransaction = dtTransaction;
    }
}
