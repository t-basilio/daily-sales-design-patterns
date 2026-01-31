package com.tbasilio.repository;

import com.tbasilio.model.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> findAll();
}
