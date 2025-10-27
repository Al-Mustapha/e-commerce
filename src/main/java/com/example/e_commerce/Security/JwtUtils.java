package com.example.e_commerce.Security;

import com.example.e_commerce.Admin.Admin;
import com.example.e_commerce.Admin.AdminRepository;
import com.example.e_commerce.ErrorHandler.UserNotFoundException;
import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.CustomerRepository;
import com.example.e_commerce.Customer.UserRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtils {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomUserDetailsService customerService;
    @Autowired
    private AdminRepository adminRepository;

    private String jwtSignKey = "myverystrongsecretmyverystrongsecretmyverystrongsecret";

    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }
    public java.util.Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }

    public boolean hasClaims(String token, String claimName){
        final Claims claims = extractAllClaims(token);
        return claims.get(claimName)!= null;
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    public Claims extractAllClaims(String token) {
        Claims body = null;
        if (!token.isEmpty())
            body = Jwts.parser().setSigningKey(getSignInKey()).parseClaimsJws(token).getBody();
        else
            throw new UserNotFoundException("Login to perform action.");
        return body;
    }
    public String createToken(Map<String, Object> claims, String subject){

        String userId = null;
        UserRole role = null;
        List<SimpleGrantedAuthority> grantedAuthorities = null;

        Customer customer =
              customerRepository.findByUsername(subject);
        Admin admin =
                adminRepository.findByUsername(subject);
        if (customer ==null && admin==null)
            throw new UserNotFoundException("No such customer exists");
        else
            if (customer ==null) {
                userId = admin.getAdminId();
                role = admin.getRole();
            }
        else {
                userId = customer.getUserId();
                role = customer.getRole();
            }

        String token = Jwts.builder()
                .setSubject(subject)
                .claim("role", role)
                .claim("userId", userId)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24h
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
        return token;
    }
    public Boolean isTokenValid(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    public String generateToken(String userDetails){
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userDetails);
    }
    public Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date(System.currentTimeMillis()));
    }
    private Key getSignInKey() {
        return Keys.hmacShaKeyFor(jwtSignKey.getBytes(StandardCharsets.UTF_8));
    }
}
