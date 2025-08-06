package com.madhuri.order_service.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderRequest {
    String customerId;
    List<OrderLineItem> items;

    @Data
    public static class OrderLineItem{
        String productId;
        int quantity;
    }
}
