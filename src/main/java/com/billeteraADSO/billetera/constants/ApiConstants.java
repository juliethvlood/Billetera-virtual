package com.billeteraADSO.billetera.constants;

/**
 * Constantes de configuracion para la API de la billetera digital.
 * Incluye prefijos de autenticacion y valores de tiempo de espera.
 */
public final class ApiConstants {

    private ApiConstants() {
    }

    public static final String BASIC_AUTH_PREFIX = "Basic ";
    public static final String BEARER_PREFIX = "Bearer ";

    public static final int CONNECT_TIMEOUT = 5000;
    public static final int READ_TIMEOUT = 10000;
}
