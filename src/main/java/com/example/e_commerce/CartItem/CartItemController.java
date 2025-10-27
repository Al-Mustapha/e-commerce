package com.example.e_commerce.CartItem;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/cartItem/")
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;

    @PostMapping("addToCart/{productId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public String addToCart(@PathVariable("productId") String product,
                            @RequestParam("quantity") Integer quantity,
                            HttpServletRequest servletRequest){
        return cartItemService.addItemToCart(product, quantity, servletRequest);
    }

    @GetMapping("findAllCartItems")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CartItem> findAllCartItems(){
        return cartItemService.getAllCartItems();
    }

    @DeleteMapping("deleteItemFromMyCart/{cartItemId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")
    public String deleteItemFromMyCart(@PathVariable("cartItemId") String cartItemId,
                                 HttpServletRequest request){
        return cartItemService.removeItemFromCart(cartItemId, request);
    }
}
