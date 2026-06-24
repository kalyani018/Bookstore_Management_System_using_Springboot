package com.vcube.bookstoremanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.bookstoremanagement.model.Order;

public interface OrderRepo extends JpaRepository<Order, Integer> {

}
