package com.billeteraADSO.billetera.enums;

/**
 * Enum que representa los estados posibles de una transaccion pendiente
 * en el proceso de pago de la billetera digital.
 */
public enum EstadoTransaccion {

    /** Transaccion creada y pendiente de confirmacion mediante token */
    PENDIENTE,
    /** Transaccion confirmada exitosamente con el token correcto */
    COMPLETADA,
    /** Transaccion que ha superado el tiempo de expiracion sin ser confirmada */
    EXPIRADA

    
}
