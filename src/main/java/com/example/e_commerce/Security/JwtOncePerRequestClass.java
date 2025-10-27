package com.example.e_commerce.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtOncePerRequestClass extends OncePerRequestFilter {
    @Autowired
    public CustomUserDetailsService customUserDetailsService;
    @Autowired
    public JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String token;
        String user;

        try {
            String header = request.getHeader("Authorization");
            if (header == null || !header.startsWith("Bearer")) {
                filterChain.doFilter(request, response);
                return;
            }
            token = header.substring(7);
            user = jwtUtils.extractUsername(token);

            if (user != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails applicationUser = customUserDetailsService.loadUserByUsername(user);

                if(jwtUtils.isTokenValid(token, applicationUser)) {
                    UsernamePasswordAuthenticationToken us =
                            new UsernamePasswordAuthenticationToken(applicationUser, null,
                                    applicationUser.getAuthorities());
                    us.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(us);
                }
            }

        } catch (UsernameNotFoundException e) {
            // Simply skip authentication and continue the chain
            filterChain.doFilter(request, response);
            return;
        } catch (Exception e) {
            // Optionally log it and continue
            e.printStackTrace();
            filterChain.doFilter(request, response);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
