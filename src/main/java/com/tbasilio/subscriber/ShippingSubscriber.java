package com.tbasilio.subscriber;

import com.tbasilio.model.Order;
import com.tbasilio.publisher.Publisher;

import java.util.List;

public class ShippingSubscriber implements Subscriber {

    private final Publisher publisher;

    public ShippingSubscriber(Publisher publisher) {
        this.publisher = publisher;
        this.publisher.subscribe(this);
    }

    @Override
    public void update() {
        List<Order> orders = publisher.getOrders();
        orders.forEach(p -> System.out.printf("""
                Agendando a entrega do pedido n°:%s com data: %s
                Produtos: [%n%s%n],%n""", p.getId(), p.getOrderDate(), p.showProducts()));

        //publisher.unsuscribe(this);
    }
}
