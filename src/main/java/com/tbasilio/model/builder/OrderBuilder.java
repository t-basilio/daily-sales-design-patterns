package com.tbasilio.model.builder;

import com.tbasilio.model.Order;
import com.tbasilio.model.Product;
import com.thoughtworks.xstream.XStream;

import java.time.LocalDate;
import java.util.List;

public class OrderBuilder {

    private final Order instance;

    public OrderBuilder() {
        this.instance = new Order();
    }

    public OrderBuilder withIdAndDate(Long id, LocalDate date) {
        instance.setId(id);
        instance.setOrderDate(date);
        return this;
    }

    @SuppressWarnings("unchecked")
    public OrderBuilder withProductsFromFile(String filename) {
        XStream xstream = new XStream();
        xstream.allowTypes(new Class[]{List.class, Product.class});

        xstream.alias("order", List.class);
        xstream.alias("product", Product.class);

        this.instance.setProducts(
                (List<Product>) xstream.fromXML(this.getClass().getResource("/" + filename))
        );
        return this;
    }

    public Order build() {
        return this.instance;
    }
}
