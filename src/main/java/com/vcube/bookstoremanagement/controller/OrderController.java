package com.vcube.bookstoremanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.bookstoremanagement.model.Order;
import com.vcube.bookstoremanagement.service.OrderService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	// Get all orders
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<Order> getAllOrders() {
		return orderService.getAllOrders();
	}

	// Get order by id
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Integer id) {
		return orderService.getOrderById(id);
	}

	// Place order
	@PreAuthorize("hasRole('CUSTOMER')")
	@PostMapping
	public Order placeOrder(@RequestBody Order order) {
		return orderService.placeOrder(order);
	}

	// Update order status
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}/status")
	public Order updateOrderStatus(@PathVariable Integer id, @RequestParam String status) {
		return orderService.updateOrderStatus(id, status);
	}
}
