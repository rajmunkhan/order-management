package com.inventoryservice.enity;

import jakarta.persistence.*;

@Entity
@Table(name="Inventory")
public class Inventory {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long itemId;

  private int stocksLeft;

  private String productName;

  public Inventory(Long itemId, int stocksLeft, String productName) {
    this.itemId = itemId;
    this.stocksLeft = stocksLeft;
    this.productName = productName;
  }

  public Inventory() {

  }

  public Long getItemId() {
    return itemId;
  }

  public void setItemId(Long itemId) {
    this.itemId = itemId;
  }

  public int getStocksLeft() {
    return stocksLeft;
  }

  public void setStocksLeft(int stocksLeft) {
    this.stocksLeft = stocksLeft;
  }

  public String getProductName() {
    return productName;
  }

  public void setProductName(String productName) {
    this.productName = productName;
  }
}
