package com.luiz.desafio.services;

import com.luiz.desafio.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public Double total(Order order) {
        return order.getBasic() - discount(order) +shippingService.shipment(order);
    }

    private Double discount(Order order) {
        double desconto = order.getDiscount()/100;
        return order.getBasic() * desconto;
    }
}
