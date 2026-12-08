package com.tachyoninc.demo_spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tachyoninc.demo_spring.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
