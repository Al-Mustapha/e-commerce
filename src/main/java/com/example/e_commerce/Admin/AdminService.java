package com.example.e_commerce.Admin;

import com.example.e_commerce.Security.JwtUtils;
import com.example.e_commerce.Customer.UserRole;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Autowired
    public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public String saveAdmin(AdminDTO adminDTO) {
        Admin admin =
                new Admin();
        admin.setFirstname(adminDTO.getFirstname());
        admin.setMiddlename(adminDTO.getMiddlename());
        admin.setLastname(adminDTO.getLastname());
        admin.setCountryOfOrigin(adminDTO.getCountryOfOrigin());
        admin.setStateOfOrigin(adminDTO.getStateOfOrigin());
        admin.setPhoneNumber(adminDTO.getPhoneNumber());
        admin.setEmail(adminDTO.getEmail());
        admin.setUsername(adminDTO.getUsername());
        admin.setRole(UserRole.ADMIN);
        admin.setEnabled(true);
        admin.setPassword(passwordEncoder.encode(adminDTO.getPassword()));
        admin.setConfirmPassword(passwordEncoder.encode(adminDTO.getConfirmPassword()));
        adminRepository.save(admin);
        return "Account created.";
    }

    public String updateAdminRecord(AdminDTO adminDTO, HttpServletRequest request) {
        String authentication =
                request.getHeader("Authentication");
        String token =
                authentication.substring(7);
        String username =
                jwtUtils.extractUsername(token);
        Admin admin =
                adminRepository.findByUsername(username);
        admin.setFirstname(adminDTO.getFirstname());
        admin.setMiddlename(adminDTO.getMiddlename());
        admin.setLastname(adminDTO.getLastname());
        admin.setCountryOfOrigin(adminDTO.getCountryOfOrigin());
        admin.setStateOfOrigin(adminDTO.getStateOfOrigin());
        admin.setPhoneNumber(adminDTO.getPhoneNumber());
        adminRepository.save(admin);
       return "Profile updated.";
    }
}
