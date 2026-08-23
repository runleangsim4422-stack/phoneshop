package com.leangsim.phoneshope.config.security;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PermissionEnum {

    BRAND_WRITE("brand:write"),
    BRAND_READ("brand:read"),
    MODEL_WRITE("model:write"),
    MODEL_READ("model:read"),
    PRODUCT_WRITE("product:write"),
    PRODUCT_READ("product:read"),
    SALE_WRITE("sale:write"),
    SALE_READ("sale:read"),
    REPORT_READ("report:read");

    private final String description;
}