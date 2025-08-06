package com.madhuri.order_service.service;


import com.madhuri.order_service.Client.CustomerClient;
import com.madhuri.order_service.Client.InventoryClient;
import com.madhuri.order_service.dto.Customer;
import com.madhuri.order_service.dto.InventoryResponse;
import com.madhuri.order_service.dto.OrderRequest;
import com.madhuri.order_service.dto.OrderResponse;
import com.madhuri.order_service.entity.Order;
import com.madhuri.order_service.entity.OrderItem;
import com.madhuri.order_service.repository.OrderRepository;
import org.springframework.beans.InvalidPropertyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    @Autowired
    InventoryClient inventoryClient;

    @Autowired
    CustomerClient customerClient;

    public OrderResponse placeOrder(OrderRequest orderRequest){
        customerClient.getById(orderRequest.getCustomerId());

        for(OrderRequest.OrderLineItem item : orderRequest.getItems()){
            InventoryResponse stock = inventoryClient.checkStock(item.getProductId());
            if(!stock.isInStock()){
                throw new RuntimeException("Product " + item.getProductId() + "is out of stock");
            }
        }
        Order order = new Order();
        order.setCustomerId(orderRequest.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        List<OrderItem> items = orderRequest.getItems().stream().map(i ->
                OrderItem.builder()
                        .productId(i.getProductId())
                        .quantity(i.getQuantity())
                        .order(order)
                        .build()
        ).toList();

        order.setItems(items);
        Order savedOrder = orderRepository.save(order);

        for (OrderItem item : savedOrder.getItems()) {
            inventoryClient.reduceStock(item.getProductId(), item.getQuantity());
        }

//        System.out.println("Customer ID: " + orderRequest.getCustomerId());
//        Customer customer = customerClient.getById(orderRequest.getCustomerId());
//        System.out.println("Fetched customer: " + customer);

        return new OrderResponse(savedOrder.getId(), savedOrder.getOrderDate());
    }
}
