package com.example.e_commerce.Customer;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("e-commerce/api/v1/customer/")
@RequiredArgsConstructor
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("viewAll")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Customer> viewAllCustomers(){
        return customerService.getAllCustomers();
    }

    @PostMapping("add")
    public String addCustomer(@RequestBody CustomerDTO customerDTO){
        return customerService.addCustomer(customerDTO);
    }

    @GetMapping("viewCustomer/{customerId}")
    @PreAuthorize("hasRole('ADMIN')")
    public CustomerDTO viewCustomer(@PathVariable("customerId") String customerId){
        return customerService.getCustomer(customerId);
    }

    @GetMapping("viewMyProfile")
    @PreAuthorize("hasRole('CUSTOMER')")
    public CustomerDTO viewMyProfile(HttpServletRequest request){
        return customerService.getCustomerProfile(request);
    }


    @DeleteMapping("deleteById/{customerId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCustomerById(@PathVariable("customerId") String customerId){
        return customerService.deleteCustomer(customerId);
    }

    @PutMapping("updateById/{customerId}")
    public String updateCustomerById(@PathVariable("customerId") String customerId,
                                 @RequestBody CustomerDTO customerDTO){
        return customerService.updateCustomer(customerId, customerDTO);
    }

    @GetMapping("verifyAccount")
    public String verifyAccount(@Param("token") String token){
        return customerService.verifyCustomerAccount(token);
    }
}
