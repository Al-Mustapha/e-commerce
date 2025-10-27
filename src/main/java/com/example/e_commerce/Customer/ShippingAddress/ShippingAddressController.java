package com.example.e_commerce.Customer.ShippingAddress;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("e-commerce/api/v1/shippingAddress/")
public class ShippingAddressController {

    @Autowired
    private ShippingAddressService shippingAddressService;

    @PostMapping("addShippingAddress")
    public String addShippingAddress(@RequestBody ShippingAddressDTO shippingAddressDTO,
                                     HttpServletRequest request){
        return shippingAddressService.addMyShippingAddress(shippingAddressDTO, request);
    }

}
