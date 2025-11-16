package com.cm.orderservice.repository;

import com.cm.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
  public interface OrderRepository extends JpaRepository<Order, UUID> {
  @Query("SELECT o FROM Order o WHERE o.consumerName LIKE :prefix")
  List<Order> findOrdersByConsumerNamePrefix(@Param("prefix") String prefix);
  }
