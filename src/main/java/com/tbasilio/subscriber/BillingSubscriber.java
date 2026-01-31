package com.tbasilio.subscriber;

import com.tbasilio.model.Order;
import com.tbasilio.publisher.Publisher;

import java.util.List;

public class BillingSubscriber implements Subscriber {

    private final Publisher publisher;

    public BillingSubscriber(Publisher publisher) {
        this.publisher = publisher;
        this.publisher.subscribe(this);
    }

    @Override
    public void update() {
        List<Order> orders = publisher.getOrders();
        orders.forEach(p -> System.out.printf("Pedido de n°: %s faturado com o preço total de: R$%.2f%n",
                p.getId(), p.totalPrice()));

        //this.publisher.unsuscribe(this);
    }
}
