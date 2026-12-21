/*
 * Copyright (c) 2026 J&T Cloud Warehouse.
 * Project: JTS-CloudwareHouse-Android
 */
package com.jt.cloudwarehouse;

public final class CloudWarehouseClient {
    public static final String PROJECT_CODE = "JTS-CloudwareHouse-Android";
    public static final String PACKAGE_ROOT = "com.jt.cloudwarehouse";
    public static final String GATEWAY = "https://wms-gw.jts-inner.corp/cloud-warehouse/v2";
    public static final int CONNECT_TIMEOUT_MS = 4000;

    private final String siteCode;
    private final String appKey;

    public CloudWarehouseClient(String siteCode, String appKey) {
        this.siteCode = siteCode;
        this.appKey = appKey;
    }

    public String locateEndpoint() {
        return GATEWAY + "/site/" + siteCode + "/locations";
    }

    public String stockEndpoint(String sku) {
        return GATEWAY + "/site/" + siteCode + "/stock/" + sku;
    }

    public String projectCode() {
        return PROJECT_CODE;
    }
}
