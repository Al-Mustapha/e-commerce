package com.example.e_commerce.Order;

import com.example.e_commerce.Cart.Cart;
import com.example.e_commerce.Cart.CartRepository;
import com.example.e_commerce.CartItem.CartItem;
import com.example.e_commerce.CartItem.CartItemRepository;
import com.example.e_commerce.ErrorHandler.OrderNotFoundException;
import com.example.e_commerce.Order.Payment.OrderPaymentStatus;
import com.example.e_commerce.OrderItem.OrderItem;
import com.example.e_commerce.OrderItem.OrderItemRepository;
import com.example.e_commerce.Product.Product;
import com.example.e_commerce.Product.ProductCategory;
import com.example.e_commerce.Product.ProductRepository;
import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.ShippingAddress.ShippingAddress;
import com.example.e_commerce.Customer.ShippingAddress.ShippingAddressRepository;
import com.example.e_commerce.Customer.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ShippingAddressRepository shippingAddressRepository;
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    public OrderService(CartItemRepository cartItemRepository, CartRepository cartRepository,
                        CustomerRepository customerRepository, OrderItemRepository orderItemRepository,
                        OrderRepository orderRepository) {
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.customerRepository = customerRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public String orderItems(HttpServletRequest request) {

        String authorization =
                request.getHeader("Authorization");
        String token =
                authorization.substring(7);

        String username =
                jwtUtils.extractUsername(token);

        Customer customer =
                (Customer) customerRepository.findByUsername(username);

        ShippingAddress shippingAddress =
                shippingAddressRepository.findByCustomer(customer);


        Cart cart =
                cartRepository.findByCustomerId(customer);

        List<CartItem> cartItems =
                cartItemRepository.findAllByCartId(cart);

        String orderId =
                "ORD-" + (int)(Math.random() * 10000);

        OrderEntity order =
                new OrderEntity();
        order.setOrderId(orderId);
        order.setCustomer(customer);
        order.setOrderDate(Date.from(Instant.now()));
        order.setDeliveryStatus(OrderDeliveryStatus.valueOf(OrderDeliveryStatus.Pending.name()));
        order.setPaymentStatus(OrderPaymentStatus.valueOf(OrderPaymentStatus.Pending.name()));
        order.setTotalAmount(0);

        if (!Objects.isNull(shippingAddress)) {
            order.setShippingAddress(shippingAddress);
        }
        orderRepository.save(order);

        Product product =
                new Product();
        for (CartItem cartItem: cartItems) {
            OrderItem orderItem =
                    new OrderItem();
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());
            orderItem.setCategory(ProductCategory.valueOf(cartItem.getCategory()).name());
            orderItem.setName(cartItem.getName());
            orderItem.setDescription(cartItem.getDescription());
            orderItem.setProductId(cartItem.getProductId());
            order.addAmountToTotal(orderItem.getPrice() * orderItem.getQuantity());
            orderRepository.save(order);

            product = productRepository.findById(cartItem.getProductId().getProductId()).get();
            product.setQuantityAvailable(product.getQuantityAvailable() - cartItem.getQuantity());
            productRepository.save(product);

            orderItem.setOrderId(orderRepository.findById(order.getOrderId()).get());
            orderItemRepository.save(orderItem);
            cartItem.setCartId(null);
            cartItem.setProductId(null);
            cartItemRepository.save(cartItem);
            cartItemRepository.delete(cartItem);
        }
        cartRepository.delete(cart);
        return "Item(s) ordered.";
    }

    public List<OrderEntity> findCustomerOrder(String customerId) {
        Customer customer =
                customerRepository.findById(customerId).get();
        return orderRepository.findAllByCustomer(customer);
    }

    public String updateDeliveryStatus(String order, OrderDeliveryStatus deliveryStatus) {
        OrderEntity ord =
                orderRepository.findById(order)
                        .orElseThrow(() -> new OrderNotFoundException("No such order exists."));
         ord.setDeliveryStatus(deliveryStatus);
         orderRepository.save(ord);
         return "Status changed.";
    }

    @Scheduled(fixedRate = 1800000)
    public void removeOrder(){
        List<OrderEntity> orderEntityList =
                orderRepository.findAll();

        for (OrderEntity order: orderEntityList) {
            if (!order.getPaymentStatus().toString().equals(OrderPaymentStatus.Paid.name())) {
             List<OrderItem> orderItems =
                     orderItemRepository.findAllByOrderId(order);
             for (OrderItem orderItem: orderItems) {
                 orderItem.setOrderId(null);
                 orderItem.setProductId(null);
                 orderItemRepository.save(orderItem);
                 orderItemRepository.delete(orderItem);
             }
             order.setCustomer(null);
             order.setShippingAddress(null);
             orderRepository.save(order);
             orderRepository.delete(order);
            }
        }
    }

    public String cancelCustomerOrder(String order, HttpServletRequest request) {

        String response = "";

        String authorization =
                request.getHeader("Authorization");
        String token =
                authorization.substring(7);
        String username =
                jwtUtils.extractUsername(token);

        Customer customer = customerRepository.findByUsername(username);

        OrderEntity ord = null;

            List<OrderEntity> orders =
                    orderRepository.findAllByCustomer(customer);
            ord =
                    orderRepository.findById(order)
                            .orElseThrow(()-> new OrderNotFoundException("No such order exists."));

            List<OrderItem> orderItemList =
                    orderItemRepository.findAllByOrderId(ord);
            Product product = new Product();

            if (orders.contains(ord)) {
                for (OrderItem orderItem: orderItemList) {
                    product =
                            productRepository.findById(orderItem.getProductId().getProductId()).get();
                    product.setQuantityAvailable(product.getQuantityAvailable() + orderItem.getQuantity());
                    productRepository.save(product);

                    orderItem.setOrderId(null);
                    orderItem.setProductId(null);
                    orderItemRepository.save(orderItem);
                    orderItemRepository.delete(orderItem);
                }
                ord.setShippingAddress(null);
                ord.setCustomer(null);
                orderRepository.save(ord);
                orderRepository.delete(ord);
                return  "Order Cancelled.";
            }
            else
                return null;
        }
}