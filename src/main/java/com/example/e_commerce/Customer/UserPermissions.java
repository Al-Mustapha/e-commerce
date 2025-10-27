package com.example.e_commerce.Customer;

public enum UserPermissions {
    CUSTOMER_READ("customer:read"),
    CUSTOMER_WRITE("customer:write"),
    CUSTOMER_DELETE("customer:delete"),
    CUSTOMER_UPDATE("customer:update"),

    PRODUCT_READ("product:read"),
    PRODUCT_WRITE("product:write"),
    PRODUCT_DELETE("product:delete"),
    PRODUCT_UPDATE("product:update"),

    CARTITEM_READ("cartitem:read"),
    CARTITEM_WRITE("cartitem:write"),
    CARTITEM_DELETE("cartitem:delete"),
    CARTITEM_UPDATE("cartitem:update");
    private final String permissions;
    UserPermissions(String permissions) {
        this.permissions = permissions;
    }

}
