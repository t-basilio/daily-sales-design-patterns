package com.tbasilio.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class Order {

    private Long id;
    private LocalDate orderDate;
    private List<Product> products;

    public BigDecimal totalPrice() {
        return products.stream()
                .map(Product::getUnitPrice)
                .reduce((price, sum) -> sum.add(price))
                .orElse(BigDecimal.ZERO);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return orderDate.format(formatter);
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public List<Product> getProducts() {
        return products;
    }

    public String showProducts() {
        return products.stream().map(Product::toString)
                .collect(Collectors.joining(",\n"));
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
