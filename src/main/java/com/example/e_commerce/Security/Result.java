package com.example.e_commerce.Security;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
public class Result {
    private String token;
    private String role;
    private String userId;

    public Result(String token, String role, String userId) {
        this.token = token;
        this.role = role;
        this.userId = userId;
    }

    public Result() {
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
