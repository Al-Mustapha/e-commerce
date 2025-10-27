package com.example.e_commerce.Customer;

import com.google.common.collect.Sets;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public enum UserRole {

    ADMIN(Sets.newHashSet(
            UserPermissions.CUSTOMER_READ,
            UserPermissions.CUSTOMER_WRITE,
            UserPermissions.CUSTOMER_UPDATE,
            UserPermissions.CUSTOMER_DELETE,
            UserPermissions.PRODUCT_READ,
            UserPermissions.PRODUCT_WRITE,
            UserPermissions.PRODUCT_UPDATE,
            UserPermissions.PRODUCT_DELETE
    )),
    CUSTOMER(Sets.newHashSet(
            UserPermissions.CUSTOMER_READ,
            UserPermissions.CUSTOMER_UPDATE,
            UserPermissions.CUSTOMER_DELETE,
            UserPermissions.PRODUCT_READ,

            UserPermissions.CARTITEM_READ,
            UserPermissions.CARTITEM_UPDATE,
            UserPermissions.CARTITEM_DELETE,
            UserPermissions.CARTITEM_WRITE
    )),
    STORE_OFFICER(
            Sets.newHashSet(
                    UserPermissions.CUSTOMER_READ,
                    UserPermissions.PRODUCT_READ,

                    UserPermissions.CARTITEM_READ,
                    UserPermissions.CARTITEM_UPDATE,
                    UserPermissions.CARTITEM_DELETE,
                    UserPermissions.CARTITEM_WRITE,

                    UserPermissions.PRODUCT_READ,
                    UserPermissions.PRODUCT_WRITE,
                    UserPermissions.PRODUCT_UPDATE,
                    UserPermissions.PRODUCT_DELETE

            )
    );



    private final Set<UserPermissions> permissionsSet;

    UserRole(Set<UserPermissions> permissionsSet) {
        this.permissionsSet = permissionsSet;
    }

    public Set<UserPermissions> getPermissionsSet(){
        return permissionsSet;
    }

    public List<SimpleGrantedAuthority> getAuthorities(){
        List perms = getPermissionsSet().stream()
                .map(permissions -> new SimpleGrantedAuthority(permissions.name()))
                .collect(Collectors.toList());
        perms.add(new SimpleGrantedAuthority("ROLE_" + this.name()));

        return perms;
    }

}
