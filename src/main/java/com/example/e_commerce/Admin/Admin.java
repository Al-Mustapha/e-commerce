package com.example.e_commerce.Admin;

import com.example.e_commerce.Customer.UserRole;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Entity
public class Admin implements UserDetails {

    @Id
    private String adminId = generateId();
    @Column(name = "firstname", length = 20, nullable = false)
    private String firstname;
    @Column(name = "middlename", length = 20)
    private String middlename;
    @Column(name = "lastname", length = 20, nullable = false)
    private String lastname;
    @Column(name = "countryOfOrigin", length = 15, nullable = false)
    private String countryOfOrigin;
    @Column(name = "stateOfOrigin", length = 15, nullable = false)
    private String stateOfOrigin;
    @Column(name = "phoneNumber", length = 15, nullable = false, unique = true)
    private String phoneNumber;
    @Column(name = "email", length = 40, nullable = false, unique = true)
    private String email;
    @Column(name = "username", length = 20, nullable = false, unique = true)
    private String username;
    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "confirmPassword", nullable = false)
    private String confirmPassword;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean enabled = isEnabled();

    public String generateId(){
        return "ADMIN-" + (int)(Math.random() * 10000);
    }

    public Admin() {
    }

    public Admin(String firstname, String middlename, String lastname,
                 String countryOfOrigin, String stateOfOrigin,
                 String phoneNumber, String email, String username,
                 String password, String confirmPassword) {
        this.firstname = firstname;
        this.middlename = middlename;
        this.lastname = lastname;
        this.countryOfOrigin = countryOfOrigin;
        this.stateOfOrigin = stateOfOrigin;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return role.getAuthorities();
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getMiddlename() {
        return middlename;
    }

    public void setMiddlename(String middlename) {
        this.middlename = middlename;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    public String getStateOfOrigin() {
        return stateOfOrigin;
    }

    public void setStateOfOrigin(String stateOfOrigin) {
        this.stateOfOrigin = stateOfOrigin;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
