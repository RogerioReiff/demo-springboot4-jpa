package com.tachyoninc.demo_spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tachyoninc.demo_spring.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
