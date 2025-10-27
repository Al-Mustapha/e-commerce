package com.example.e_commerce.Cart;

import com.example.e_commerce.CartItem.CartItem;
import com.example.e_commerce.CartItem.CartItemDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/cart/")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("viewAllCarts")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CartDTO> viewAllCart(){
        return cartService.findAllCarts();
    }

    @GetMapping("viewMyCartItems")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<CartItemDTO> viewMyCartItems(HttpServletRequest httpServletRequest){
        return cartService.findCartByCustomer(httpServletRequest);
    }

    @DeleteMapping("clearCart")
    @PreAuthorize("hasRole('CUSTOMER')")
    public String clearCart(HttpServletRequest request){
        return cartService.removeCartItems(request);
    }
}
