package lab1.service;

import lab1.method.PaymentMethod;
import lab1.model.Order;

public class OrderPaymentService {

    public void payOrder(Order order, PaymentMethod method){
        method.pay(order.getAmount());
        order.markPaid();
    }

}
