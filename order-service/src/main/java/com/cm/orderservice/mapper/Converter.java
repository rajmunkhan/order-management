package com.cm.orderservice.mapper;

import com.cm.orderservice.dto.OrderDTO;
import com.cm.orderservice.entity.Order;

public class Converter {
  public static Order mapDTOtoOrder(OrderDTO orderDTO){
    return new Order(
        orderDTO.getConsumerName(),
        orderDTO.getConsumerAddress(),
        orderDTO.getMailId(),
        orderDTO.getOrderItem()
    );
  }

  public static OrderDTO mapOrdertoOrderDTO(Order order){
    return new OrderDTO(
        order.getOrderId(),
        order.getConsumerName(),
        order.getConsumerAddress(),
        order.getMailId(),
        order.getOrderItem()
    );
  }
}
