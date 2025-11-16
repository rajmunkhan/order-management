package com.cm.orderservice.controller;

import com.cm.orderservice.dto.OrderDTO;
import com.cm.orderservice.service.OrderServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/order")
public class ServiceController {
    private OrderServiceImpl orderService;

    public ServiceController(OrderServiceImpl orderService){
      this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO orderDTO){
      return new ResponseEntity<>(orderService.createOrder(orderDTO), HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable("id") UUID id){
      return ResponseEntity.ok(orderService.getOrder(id));
    }

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getOrders(@RequestParam("consumerName") String name){
      return ResponseEntity.ok(orderService.getOrders(name+"%"));
    }
}
