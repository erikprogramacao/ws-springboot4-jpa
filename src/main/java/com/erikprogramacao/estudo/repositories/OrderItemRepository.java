package com.erikprogramacao.estudo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erikprogramacao.estudo.entities.OrderItem;
import com.erikprogramacao.estudo.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK>{

}
