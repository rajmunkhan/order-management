package com.cm.orderservice.service;

import com.cm.orderservice.dto.OrderDTO;
import com.cm.orderservice.entity.Order;

import java.util.List;
import java.util.UUID;

public interface OrderService {
  public OrderDTO createOrder(OrderDTO orderDTO);
  public OrderDTO getOrder(UUID orderId);
  public List<OrderDTO> getOrders(String consumerName);
}
