package com.example.e_commerce.Customer.ShippingAddress;

import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ShippingAddressService {

    @Autowired
    private ShippingAddressRepository shippingAddressRepository;

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private JwtUtils jwtUtils;
    public String addMyShippingAddress(ShippingAddressDTO shippingAddressDTO, HttpServletRequest request) {
        String authorization =
                request.getHeader("Authorization");
        String token =
                authorization.substring(7);
        String username =
              jwtUtils.extractUsername(token);

        Customer customer =
                (Customer) customerRepository.findByUsername(username);

        if (!Objects.isNull(customer) && Objects.isNull(shippingAddressRepository.findByCustomer(customer))) {
            ShippingAddress shippingAddress =
                    new ShippingAddress();
                            shippingAddress.setCountry(shippingAddressDTO.getCountry());
                            shippingAddress.setState(shippingAddressDTO.getState());
                            shippingAddress.setCity(shippingAddressDTO.getCity());
                            shippingAddress.setPostalCode(shippingAddressDTO.getPostalCode());
                            shippingAddress.setCustomer(customer);
            shippingAddressRepository.save(shippingAddress);
        }
        return "Shipping address added.";
    }
}
