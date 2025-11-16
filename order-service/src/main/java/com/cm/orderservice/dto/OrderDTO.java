package com.cm.orderservice.dto;

import java.util.UUID;

public class OrderDTO {
  private UUID id;
  private String consumerName;
  private String consumerAddress;
  private String mailId;
  private String orderItem;

  public OrderDTO(UUID id, String consumerName, String consumerAddress, String mailId, String orderItem) {
    this.id = id;
    this.consumerName = consumerName;
    this.consumerAddress = consumerAddress;
    this.mailId = mailId;
    this.orderItem = orderItem;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getConsumerName() {
    return consumerName;
  }

  public void setConsumerName(String consumerName) {
    this.consumerName = consumerName;
  }

  public String getMailId() {
    return mailId;
  }

  public void setMailId(String mailId) {
    this.mailId = mailId;
  }

  public String getConsumerAddress() {
    return consumerAddress;
  }

  public void setConsumerAddress(String consumerAddress) {
    this.consumerAddress = consumerAddress;
  }

  public String getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(String orderItem) {
    this.orderItem = orderItem;
  }

}
