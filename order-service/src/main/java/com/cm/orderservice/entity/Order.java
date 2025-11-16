package com.cm.orderservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private UUID orderId;

  private String consumerName;

  private String consumerAddress;

  @NotNull
  private String mailId;

  private String orderItem;

  // DEFAULT CONSTRUCTOR
  public Order() {
  }

  public Order(String consumerName, String consumerAddress, String mailId, String orderItem) {
    this.consumerName = consumerName;
    this.consumerAddress = consumerAddress;
    this.mailId = mailId;
    this.orderItem = orderItem;
  }

  public UUID getOrderId() {
    return orderId;
  }

  public void setOrderId(UUID orderId) {
    this.orderId = orderId;
  }

  public String getConsumerName() {
    return consumerName;
  }

  public void setConsumerName(String consumerName) {
    this.consumerName = consumerName;
  }

  public String getConsumerAddress() {
    return consumerAddress;
  }

  public void setConsumerAddress(String consumerAddress) {
    this.consumerAddress = consumerAddress;
  }

  public String getMailId() {
    return mailId;
  }

  public void setMailId(String mailId) {
    this.mailId = mailId;
  }

  public String getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(String orderItem) {
    this.orderItem = orderItem;
  }
}
