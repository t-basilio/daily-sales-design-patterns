package com.tbasilio.repository;

import com.tbasilio.model.Order;
import com.tbasilio.model.builder.OrderBuilder;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {

    @Override
    public List<Order> findAll() {

        Order order1 = new OrderBuilder()
                .withIdAndDate(1L, LocalDate.now())
                .withProductsFromFile("order-1.xml")
                .build();

        Order order2 = new OrderBuilder()
                .withIdAndDate(2L, LocalDate.now())
                .withProductsFromFile("order-2.xml")
                .build();

        return Arrays.asList(order1, order2);
    }
}
