package com.example.e_commerce.OrderItem;

import com.example.e_commerce.Order.OrderEntity;
import com.example.e_commerce.Order.OrderRepository;
import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    public List<OrderItemDTO> findOrderedItems(String orderId, HttpServletRequest request) {

        OrderEntity order =
                orderRepository.findById(orderId).get();

        String authorization =
                request.getHeader("Authorization");
        String token =
                authorization.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Customer customer =
                (Customer) customerRepository.findByUsername(username);

        List<OrderEntity> orders =
                orderRepository.findAllByCustomer(customer);
        
        List<OrderItem> orderItems =
                null;

        List<OrderItemDTO> orderItemDTOList =
                new ArrayList<>();

        if (orders.contains(order))
            orderItems =
                    orderItemRepository.findAllByOrderId(order);
        for (OrderItem orderItem: orderItems)  {
            OrderItemDTO orderItemDTO =
                    new OrderItemDTO();
            orderItemDTO.setOrderItemId(orderItem.getOrderItemId());
            orderItemDTO.setName(orderItem.getName());
            orderItemDTO.setDescription(orderItem.getDescription());
            orderItemDTO.setCategory(orderItem.getCategory());
            orderItemDTO.setPrice(orderItem.getPrice());
            orderItemDTO.setProductId(orderItem.getProductId().getProductId());
            orderItemDTO.setQuantity(orderItem.getQuantity());
            orderItemDTO.setOrderId(orderItem.getOrderId().getOrderId());
            orderItemDTOList.add(orderItemDTO);
        }

        return orderItemDTOList;
    }
}
