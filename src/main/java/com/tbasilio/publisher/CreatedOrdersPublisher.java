package com.tbasilio.publisher;

import com.tbasilio.subscriber.Subscriber;
import com.tbasilio.model.Order;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CreatedOrdersPublisher implements Publisher {

    private final Set<Subscriber> subscribers;
    private List<Order> orders;

    private static CreatedOrdersPublisher instance;

    public static CreatedOrdersPublisher getInstance() {
        if (instance == null) instance = new CreatedOrdersPublisher();
        return instance;
    }

    private CreatedOrdersPublisher() {
        this.subscribers = new HashSet<>();
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        this.subscribers.forEach(Subscriber::update);
    }

    @Override
    public void getNewOrders(List<Order> orders) {
        this.orders = orders;
        this.notifySubscribers();
    }

    @Override
    public List<Order> getOrders() {
        return this.orders;
    }

}
