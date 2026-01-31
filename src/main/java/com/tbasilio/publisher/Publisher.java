package com.tbasilio.publisher;

import com.tbasilio.subscriber.Subscriber;
import com.tbasilio.model.Order;

import java.util.List;

public interface Publisher {

    void subscribe(Subscriber subscriber);
    void unsubscribe(Subscriber subscriber);
    void notifySubscribers();
    void getNewOrders(List<Order> orders);
    List<Order> getOrders();
}
