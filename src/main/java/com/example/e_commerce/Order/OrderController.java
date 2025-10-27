package com.example.e_commerce.Order;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/order/")
public class OrderController {

    @Autowired
    private OrderService orderService;


    @PostMapping("orderCartItems")
    public String orderCartItems(HttpServletRequest request){
        return orderService.orderItems(request);
    }

    @GetMapping("findCustomerOrders/{customerId}")
    @PreAuthorize("hasRole('ADMIN')")
    public List<OrderEntity> findCustomerOrders(@PathVariable("customerId") String customerId){
     return orderService.findCustomerOrder(customerId);
    }

    @PutMapping("updateOrderDeliveryStatus/{order}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateOrderDeliveryStatus(@PathVariable("order") String order,
                                            @RequestParam("deliveryStatus") OrderDeliveryStatus deliveryStatus){
        return orderService.updateDeliveryStatus(order, deliveryStatus);
    }

    @DeleteMapping("cancelOrder/{order}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public String cancelOrder(@PathVariable("order") String order,
                              HttpServletRequest request){
        return orderService.cancelCustomerOrder(order, request);
    }
}
