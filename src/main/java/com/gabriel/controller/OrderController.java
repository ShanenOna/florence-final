package com.gabriel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gabriel.entity.OrderData;
import com.gabriel.repository.OrderRepository;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderRepository orderRepo;

    @GetMapping
    public List<OrderData> getAll() {
        return orderRepo.findAll();
    }

    @PostMapping
    public OrderData create(@RequestBody OrderData order) {
        return orderRepo.save(order);
    }
}
