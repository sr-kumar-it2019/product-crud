package com.myfirstproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myfirstproject.entity.Order;
import com.myfirstproject.entity.Product;
import com.myfirstproject.repository.OrderRepository;
import com.myfirstproject.repository.ProductRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    public Order createOrder(List<Long> productIds) {

        List<Product> products = productRepository.findAllById(productIds);

        double total = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();

        Order order = new Order();
        order.setProducts(products);
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}
