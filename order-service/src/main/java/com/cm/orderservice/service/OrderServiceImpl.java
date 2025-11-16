package com.cm.orderservice.service;

import com.cm.orderservice.dto.OrderDTO;
import com.cm.orderservice.entity.Order;
import com.cm.orderservice.exceptions.OrderNotFoundException;
import com.cm.orderservice.mapper.Converter;
import com.cm.orderservice.repository.OrderRepository;
import inventory.InventoryResonse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService{
  private final OrderRepository orderRepository;
  private InventoryClient inventoryClient;

  public OrderServiceImpl(OrderRepository orderRepository, InventoryClient inventoryClient) {
    this.orderRepository = orderRepository;
    this.inventoryClient = inventoryClient;
  }

  @Override
  public OrderDTO createOrder(OrderDTO orderDTO) {
    Order order = Converter.mapDTOtoOrder(orderDTO);
    InventoryResonse res =inventoryClient.getNumberOfItemsLeft(5L);
    System.out.println(res);
    Order createdOrder = orderRepository.save(order);
    return Converter.mapOrdertoOrderDTO(createdOrder);
  }

  @Override
  public OrderDTO getOrder(UUID orderId) {
    Order order = orderRepository.findById(orderId)
        .orElseThrow(()-> new OrderNotFoundException("Order Not Found"));
    return Converter.mapOrdertoOrderDTO(order);
  }

  @Override
  public List<OrderDTO> getOrders(String consumerName) {
    List<Order> orders = orderRepository.findOrdersByConsumerNamePrefix(consumerName);
    return orders.stream().map((order)->Converter.mapOrdertoOrderDTO(order))
        .collect(Collectors.toList());
  }
}
