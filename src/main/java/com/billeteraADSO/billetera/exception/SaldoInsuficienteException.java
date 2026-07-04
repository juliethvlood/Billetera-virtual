package com.billeteraADSO.billetera.exception;

/**
 * Excepcion personalizada que se lanza cuando el saldo de la billetera
 * es insuficiente para realizar una operacion de pago.
 */
public class SaldoInsuficienteException extends RuntimeException {
    /**
     * Crea una nueva excepcion de saldo insuficiente.
     *
     * @param message Mensaje descriptivo del error
     */
    public SaldoInsuficienteException(String message) {
        super(message);
    }
}
