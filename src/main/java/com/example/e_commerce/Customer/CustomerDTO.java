package com.example.e_commerce.Customer;

import lombok.Data;

@Data
public class CustomerDTO {
    private String firstname;
    private String middlename;
    private String lastname;
    private String countryOfOrigin;
    private String stateOfOrigin;
    private String phoneNumber;
    private String email;
    private String username;
    private String password;
    private String confirmPassword;

    public CustomerDTO() {
    }

    public CustomerDTO(String firstname, String middlename, String lastname,
                       String countryOfOrigin, String stateOfOrigin, String phoneNumber,
                       String email, String username, String password,
                       String confirmPassword) {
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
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
}
