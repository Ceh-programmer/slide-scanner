package com.techelevator.controller;

import com.techelevator.dao.SlideOrderDao;
import com.techelevator.model.SlideOrder;
import com.techelevator.model.StatusUpdateRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class SlideOrderController {
    private final SlideOrderDao slideOrderDao;

    public SlideOrderController(SlideOrderDao slideOrderDao) {
        this.slideOrderDao = slideOrderDao;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<SlideOrder> getAllOrders() {
        return slideOrderDao.getAllOrders();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/user/{userId}")
    public List<SlideOrder> getOrdersByUserId(@PathVariable int userId) {
        return slideOrderDao.getOrdersByUserId(userId);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{slideId}")
    public SlideOrder getOrderById(@PathVariable int slideId) {
        return slideOrderDao.getOrderById(slideId);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    public SlideOrder createOrder(@RequestBody SlideOrder newOrder) {
        return slideOrderDao.createOrder(newOrder);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{slideId}")
    public String deleteOrder(@PathVariable int slideId) {
        slideOrderDao.deleteOrder(slideId);
        return "Slide order deleted successfully.";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{slideId}/status")
    public SlideOrder updateScanStatus(@PathVariable int slideId, @RequestBody StatusUpdateRequest request) {
        return slideOrderDao.updateScanStatus(slideId, request.getNewStatus());
    }

}
