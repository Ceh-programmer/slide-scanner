package com.techelevator.dao;

import com.techelevator.model.SlideOrder;

import java.util.List;

public interface SlideOrderDao {
    List<SlideOrder> getAllOrders();
    List<SlideOrder> getOrdersByUserId(int userId);
    SlideOrder getOrderById(int slideId);
    SlideOrder createOrder(SlideOrder newOrder);
    boolean updateOrderStatus(int slideId, String newStatus);
    boolean deleteOrder(int slideId);

    SlideOrder updateScanStatus(int slideId, String newStatus);
}
