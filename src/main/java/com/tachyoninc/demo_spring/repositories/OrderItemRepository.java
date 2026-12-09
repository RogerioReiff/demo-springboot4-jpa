package com.tachyoninc.demo_spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tachyoninc.demo_spring.entities.OrderItem;
import com.tachyoninc.demo_spring.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {

}
