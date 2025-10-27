package com.example.e_commerce.OrderItem;

import com.example.e_commerce.Order.OrderEntity;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/orderItem/")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @GetMapping("findOrderItems/{order}")
    public List<OrderItemDTO> findOrderItems(@PathVariable("order") String order,
                                              HttpServletRequest request){
        return orderItemService.findOrderedItems(order, request);
    }
}
