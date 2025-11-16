package com.inventoryservice.service;

import com.inventoryservice.enity.Inventory;
import com.inventoryservice.repository.InventoryRpository;
import inventory.InventoryRequest;
import inventory.InventoryResonse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class InventoryServiceImpl extends inventory.InventoryServiceGrpc.InventoryServiceImplBase {

  private InventoryRpository inventoryRpository;
  public InventoryServiceImpl(InventoryRpository inventoryRpository){
    this.inventoryRpository = inventoryRpository;
  }

  @Override
  public void checkCurrentStock(InventoryRequest request, StreamObserver<InventoryResonse> responseObserver) {

    Inventory inventory = inventoryRpository.findInventoryByItemId(request.getStockId());

    InventoryResonse res = InventoryResonse.newBuilder().setNbOfStock(inventory.getStocksLeft()).build();

    responseObserver.onNext(res);
    responseObserver.onCompleted();
  }
}
