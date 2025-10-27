package com.example.e_commerce.CartItem;

import com.example.e_commerce.Cart.Cart;
import com.example.e_commerce.Cart.CartRepository;
import com.example.e_commerce.ErrorHandler.CartItemNotFoundException;
import com.example.e_commerce.ErrorHandler.InsufficientStockException;
import com.example.e_commerce.ErrorHandler.ProductNotFound;
import com.example.e_commerce.Product.Product;
import com.example.e_commerce.Product.ProductRepository;
import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartItemService {
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    public CartItemService(CartItemRepository cartItemRepository,
                           ProductRepository productRepository,
                           CustomerRepository customerRepository,
                           CartRepository cartRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
    }

    public String addItemToCart(String product, Integer quantity,
                                HttpServletRequest servletRequest) {

        String header = servletRequest.getHeader("Authorization");
        String token = header.substring(7);
        String username =
                jwtUtils.extractUsername(token);

        Customer customer =
                (Customer) customerRepository.findByUsername(username);

        CartItem cartItem =
                new CartItem();
        Optional<Product> prod =
                Optional.ofNullable(productRepository.findById(product).get());

        if (prod.isPresent()) {

            Optional<Cart> cart =
                    Optional.ofNullable(cartRepository.findByCustomerId(customer));
            if (!cart.isPresent()) {
                Cart userCart =
                        new Cart(customer, Date.from(Instant.now()));
                cartRepository.save(userCart);
            }

            if (quantity - prod.get().getQuantityAvailable() < 0) {
                cartItem.setQuantity(quantity);
                cartItem.setCategory(prod.get().getCategory());
                cartItem.setName(prod.get().getName());
                cartItem.setPrice(prod.get().getPrice());
                cartItem.setDescription(prod.get().getDescription());
                cartItem.setProductId(prod.get());
                cartItem.setQuantity(quantity);
                cartItem.setCartId(cartRepository.findByCustomerId(customer));
                cartItemRepository.save(cartItem);
                return "Item added to cart.";
            }
            else if (quantity - prod.get().getQuantityAvailable() >= 0)
                throw new InsufficientStockException("Insufficient Stock");
            else
                return "Item already added to cart.";
        }
        else
            throw new ProductNotFound("No such product exists.");
    }
    public List<CartItem> getAllCartItems() {
        return cartItemRepository.findAll();
    }
    public String removeItemFromCart(String cartItemId, HttpServletRequest request) {

        String header = request.getHeader("Authorization");
        String token = header.substring(7);
        String username =
                jwtUtils.extractUsername(token);

        Customer customer =
                (Customer) customerRepository.findByUsername(username);

        Cart cart =
                cartRepository.findByCustomerId(customer);

        List<CartItem> cartItemList =
                cartItemRepository.findAllByCartId(cart)
                        .stream().toList();

        Optional<CartItem> cartItem =
                cartItemList.stream()
                        .map(cartItem1 -> cartItemRepository.findById(cartItem1.getCartItemId()))
                        .findAny()
                        .orElseThrow(() -> new CartItemNotFoundException("No Item with " + cartItemId + " exists."));

        if (cartItem.isPresent()) {
            cartItem.get().setCartId(null);
            cartItem.get().setProductId(null);
            cartItemRepository.delete(cartItem.get());
        }
        return "CartItem: {" + cartItem.get() + "} has been deleted.";
    }
}
