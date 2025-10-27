package com.example.e_commerce.Customer;

import com.example.e_commerce.Cart.CartRepository;
import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.AccountVerification.AccountVerification;
import com.example.e_commerce.Customer.AccountVerification.AccountVerificationRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;
import java.util.UUID;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private AccountVerificationRepository accountVerificationRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public String addCustomer(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDTO, customer);
        customer.setRole(UserRole.CUSTOMER);
        customer.setPassword(passwordEncoder.encode(customerDTO.getPassword()));
        customer.setConfirmPassword(passwordEncoder.encode(customerDTO.getConfirmPassword()));
        String token =
                UUID.randomUUID().toString();
        AccountVerification accountVerification =
                new AccountVerification();
        accountVerification.setUser(customer);
        accountVerification.setToken(token);

        String link =
                "http://localhost:8080/e-commerce/api/v1/user/verifyAccount?token=" + token;

        accountVerificationRepository.save(accountVerification);
        return "Registration successful. Click the link to verify: " + link;
    }
    public CustomerDTO getCustomer(String customerId) {
        Customer customer =
                customerRepository.findById(customerId).get();
        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setFirstname(customer.getFirstname());
        customerDTO.setMiddlename(customer.getMiddlename());
        customerDTO.setLastname(customer.getLastname());
        customerDTO.setEmail(customer.getEmail());
        customerDTO.setCountryOfOrigin(customer.getCountryOfOrigin());
        customerDTO.setStateOfOrigin(customer.getStateOfOrigin());
        customerDTO.setPhoneNumber(customer.getPhoneNumber());

        return customerDTO;
    }
    public String deleteCustomer(String customerId) {
        customerRepository.deleteById(customerId);
        return "Customer deleted successfully.";
    }
    public String updateCustomer(String customerId, CustomerDTO customerDTO) {
        Customer customer =
                customerRepository.findById(customerId).get();
        customer.setFirstname(customerDTO.getFirstname());
        customer.setMiddlename(customerDTO.getMiddlename());
        customer.setLastname(customerDTO.getLastname());
        customer.setCountryOfOrigin(customer.getCountryOfOrigin());
        customer.setStateOfOrigin(customer.getStateOfOrigin());
        customer.setPhoneNumber(customer.getPhoneNumber());
        customerRepository.save(customer);
        return "Customer with userId: " + customerId + " has been updated.";
    }

    public String verifyCustomerAccount(String token) {
        AccountVerification accountVerification =
                accountVerificationRepository.findByToken(token);

        Customer customer =
                accountVerification.getUser();

        Calendar calendar =
                Calendar.getInstance();

        if (token.equals("")) {
            return "No token passed.";
        }

        if (accountVerification.getExpirationTime().getTime() - calendar.getTimeInMillis() < 0) {
            accountVerificationRepository.delete(accountVerification);
            return "Token expired. Try Creating account again.";
        }
        customer.setEnabled(true);
        customerRepository.save(customer);
        return "Account Verified. Proceed to login.";
    }

    public CustomerDTO getCustomerProfile(HttpServletRequest request) {
        String authentication =
                request.getHeader("Authentication");
        String token =
                authentication.substring(7);
        String username =
                jwtUtils.extractUsername(token);
        Customer customer =
                customerRepository.findByUsername(username);

        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFirstname(customer.getFirstname());
        customerDTO.setMiddlename(customer.getMiddlename());
        customerDTO.setLastname(customer.getLastname());
        customerDTO.setEmail(customer.getEmail());
        customerDTO.setCountryOfOrigin(customer.getCountryOfOrigin());
        customerDTO.setStateOfOrigin(customer.getStateOfOrigin());
        customerDTO.setPhoneNumber(customer.getPhoneNumber());
        return customerDTO;
    }
}
