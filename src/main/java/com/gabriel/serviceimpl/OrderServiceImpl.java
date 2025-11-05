package com.gabriel.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gabriel.entity.OrderData;
import com.gabriel.repository.OrderRepository;
import com.gabriel.service.OrderService;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Override
    public OrderData createOrder(OrderData order) {
        return orderRepo.save(order);
    }

    @Override
    public List<OrderData> getAllOrders() {
        return orderRepo.findAll();
    }
}
