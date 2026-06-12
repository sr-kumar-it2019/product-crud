package com.myfirstproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myfirstproject.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
