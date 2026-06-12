package com.myfirstproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myfirstproject.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
