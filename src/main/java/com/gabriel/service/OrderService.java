package com.gabriel.service;

import com.gabriel.entity.OrderData;
import java.util.List;

public interface OrderService {
    OrderData createOrder(OrderData order);
    List<OrderData> getAllOrders();
}
