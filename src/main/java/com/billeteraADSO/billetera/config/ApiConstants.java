package com.billeteraADSO.billetera.config;

public final class ApiConstants {
    // Evita instanciación
    private ApiConstants() {
    }

    // Prefijos de header
    public static final String BASIC_AUTH_PREFIX = "Basic ";
    public static final String BEARER_PREFIX = "Bearer ";
    // Timeouts (ms)
    public static final int CONNECT_TIMEOUT = 5000;
    public static final int READ_TIMEOUT = 10000;
}