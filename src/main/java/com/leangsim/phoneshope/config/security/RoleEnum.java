package com.leangsim.phoneshope.config.security;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Set;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum RoleEnum {

    ADMIN(Set.of(
            PermissionEnum.BRAND_READ,
            PermissionEnum.BRAND_WRITE,
            PermissionEnum.MODEL_READ,
            PermissionEnum.MODEL_WRITE,
            PermissionEnum.PRODUCT_READ,
            PermissionEnum.PRODUCT_WRITE,
            PermissionEnum.SALE_READ,
            PermissionEnum.SALE_WRITE,
            PermissionEnum.REPORT_READ
    )),

    SALE(Set.of(
            PermissionEnum.BRAND_READ,
            PermissionEnum.MODEL_READ,
            PermissionEnum.PRODUCT_READ,
            PermissionEnum.SALE_READ,
            PermissionEnum.SALE_WRITE
    )),

    USER(Set.of(
            PermissionEnum.BRAND_READ,
            PermissionEnum.MODEL_READ,
            PermissionEnum.PRODUCT_READ
    ));

    private final Set<PermissionEnum> permissions;

    public Set<SimpleGrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> authorities = permissions.stream()
                .map(p -> new SimpleGrantedAuthority(p.getDescription()))
                .collect(Collectors.toSet());
        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));

            return  authorities;

    }
}