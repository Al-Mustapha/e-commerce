package com.example.e_commerce.Cart;

import com.example.e_commerce.CartItem.CartItem;
import com.example.e_commerce.CartItem.CartItemDTO;
import com.example.e_commerce.CartItem.CartItemRepository;
import com.example.e_commerce.ErrorHandler.NoCartAvailableException;
import com.example.e_commerce.ErrorHandler.UserNotFoundException;
import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private CustomerRepository customerRepository;

    public List<CartDTO> findAllCarts() {
        List<Cart> carts =
                cartRepository.findAll();
        List<CartDTO> cartDTOList =
                new ArrayList<>();

        for (Cart cart: carts) {
            CartDTO cartDTO =
                    new CartDTO();
            cartDTO.setCartId(cart.getCartId());
            cartDTO.setCreatedAt(cart.getCreatedAt());
            cartDTO.setCustomerId(cart.getCustomerId().getUserId());
            cartDTOList.add(cartDTO);
        }
        return cartDTOList;
    }
    public List<CartItemDTO> findCartByCustomer(HttpServletRequest httpServletRequest) {

        String authorization =
                httpServletRequest.getHeader("Authorization");
        String token  =
                authorization.substring(7);
        String username =
                jwtUtils.extractUsername(token);

        Customer customer =
                customerRepository.findByUsername(username);

        Cart cart =
                cartRepository.findByCustomerId(customer);
        List<CartItem> cartItems =
                cartItemRepository.findAllByCartId(cart);


        List<CartItemDTO> cartItemDTOs =
                new ArrayList<>();

        for(CartItem cartItem: cartItems) {
            CartItemDTO cartItemDTO =
                    new CartItemDTO();
            cartItemDTO.setCartItemId(cartItem.getCartItemId());
            cartItemDTO.setQuantity(cartItem.getQuantity());
            cartItemDTO.setCartId(cartItem.getCartId().getCartId());
            cartItemDTO.setName(cartItem.getName());
            cartItemDTO.setCategory(cartItem.getCategory());
            cartItemDTO.setDescription(cartItem.getDescription());
            cartItemDTO.setPrice(cartItem.getPrice());
            cartItemDTO.setProductId(cartItem.getProductId().getProductId());
            cartItemDTOs.add(cartItemDTO);
        }
        return cartItemDTOs;
    }

    public String removeCartItems(HttpServletRequest request) {
        String result = null;
        String authorization =
                request.getHeader("Authorization");
        Optional<Customer> customer = null;
        String token =
                authorization.substring(7);
        if (!token.isBlank()) {
            String username =
                    jwtUtils.extractUsername(token);
            customer =
                    Optional.ofNullable(customerRepository.findByUsername(username));

            if (customer.isPresent()) {
                Cart cart =
                        cartRepository.findByCustomerId(customer
                                .orElseThrow(() -> new NoCartAvailableException("No cart exist for customer")));

                List<CartItem> cartItemList =
                        cartItemRepository.findAllByCartId(cart);
                for (CartItem cartItem: cartItemList) {
                    cartItem.setCartId(null);
                    cartItem.setProductId(null);
                    cartItemRepository.save(cartItem);
                    cartItemRepository.delete(cartItem);
                }
                if (cart != null) {
                    cart.setCustomerId(null);
                    cartRepository.save(cart);
                    cartRepository.delete(cart);
                    result = "Cart items deleted.";
                }
            }
            else
                result = "No customer details provided.";
        }
        else throw new UserNotFoundException("No customer details provided.");
        return result;
    }
}
