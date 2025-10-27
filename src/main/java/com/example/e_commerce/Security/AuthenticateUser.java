package com.example.e_commerce.Security;

import com.example.e_commerce.Admin.Admin;
import com.example.e_commerce.Admin.AdminRepository;
import com.example.e_commerce.ErrorHandler.UserNotFoundException;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user/v1/")
@Slf4j
public class AuthenticateUser {

    @Autowired
   private AuthenticationManager authenticationManager;

    @Autowired
    public JwtUtils jwtUtils;

    @Autowired
    public CustomUserDetailsService customUserDetailsService;

    @Autowired
    public CustomerRepository customerRepository;
    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("authenticate")
    public ResponseEntity<?> authenticateUser(@RequestBody UserRequest userRequest){

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userRequest.getUsername(), userRequest.getPassword()));
        }
        catch (UserNotFoundException e){
            throw new UserNotFoundException("No customer with such details");
        }

       String token = jwtUtils.generateToken(userRequest.getUsername());
       String username = jwtUtils.extractUsername(token);
       Optional<Customer> user =
                Optional.ofNullable(customerRepository.findByUsername(username));
       Optional<Admin> admin =
               Optional.ofNullable(adminRepository.findByUsername(username));

       Claims claims = null;
       String role = null;
       String userId = null;
       if (user.isEmpty() && admin.isEmpty()){
           throw new UserNotFoundException("No such us exists");
       }
       else {
           if (user.isEmpty()) {
               claims = jwtUtils.extractAllClaims(token);
               role = admin.get().getRole().name();
               userId = admin.get().getAdminId();
           }
           else {
               claims = jwtUtils.extractAllClaims(token);
               role = user.get().getRole().name();
               userId = user.get().getUserId();
           }
           Result result =
                   new Result(token, role, userId);
           return ResponseEntity.ok(result);
       }
    }

    @PostMapping("extractClaims/{token}")
    @ResponseBody
    public Claims extractClaimsUsingToken(@PathVariable("token") String token){
        return jwtUtils.extractAllClaims(token);
    }

}
