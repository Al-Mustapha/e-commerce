package com.example.e_commerce.Security;

import com.example.e_commerce.Admin.Admin;
import com.example.e_commerce.Admin.AdminRepository;
import com.example.e_commerce.ErrorHandler.UserNotFoundException;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails userDetails = null;
        Customer customer =
                customerRepository.findByUsername(username);
        Admin admin =
                adminRepository.findByUsername(username);

        if (customer ==null && admin==null)
            throw new UserNotFoundException("No such customer exists");
        else
            if (customer ==null)
                userDetails = admin;
            else
                userDetails = customer;
        return userDetails;
    }
}
