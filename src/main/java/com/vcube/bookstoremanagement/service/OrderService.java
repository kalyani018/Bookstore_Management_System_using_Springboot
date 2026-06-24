package com.vcube.bookstoremanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.bookstoremanagement.Repository.OrderRepo;
import com.vcube.bookstoremanagement.exception.ResourceNotFoundException;
import com.vcube.bookstoremanagement.model.Order;

@Service
public class OrderService {

	@Autowired
    private OrderRepo orderRepo;

    public List<Order> getAllOrders(){
        return orderRepo.findAll();
    }

    public Order placeOrder(Order order){

        if(order.getQuantity() <= 0){
            throw new RuntimeException("Quantity must be greater than 0");
        }

        order.setOrderStatus("PENDING"); // default status

        return orderRepo.save(order);
    }

    public Order getOrderById(Integer id){
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }
    public Order updateOrderStatus(Integer id, String status) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));

        order.setOrderStatus(status);

        return orderRepo.save(order);
    }
}

