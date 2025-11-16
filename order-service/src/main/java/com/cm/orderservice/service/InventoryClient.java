package com.cm.orderservice.service;

import inventory.InventoryRequest;
import inventory.InventoryResonse;
import inventory.InventoryServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class InventoryClient {

  @GrpcClient("inventory-service")
  private InventoryServiceGrpc.InventoryServiceBlockingStub stub;

  public InventoryResonse getNumberOfItemsLeft(Long productId){
    InventoryRequest req= InventoryRequest.newBuilder().setStockId(productId).build();
    return stub.checkCurrentStock(req);
  }

}
