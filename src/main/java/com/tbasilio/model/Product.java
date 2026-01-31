package com.tbasilio.model;

import java.math.BigDecimal;

public class Product {

    private String description;
    private Integer quantity;
    private BigDecimal unitPrice;

    public Product(String description, Integer quantity, BigDecimal unitPrice) {
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return String.format("   {%n     Descrição: %s%n     Quantidade: %s%n     Valor: R$%.2f%n   }",
                this.description, this.quantity, this.unitPrice);
    }
}
