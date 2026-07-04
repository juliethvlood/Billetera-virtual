package com.billeteraADSO.billetera.dto;

import java.math.BigDecimal;

import lombok.Data;

/**
 * DTO de solicitud para recargar saldo en la billetera de un cliente.
 */
@Data
public class RecargaRequestDTO {

    /** Número de documento del cliente. */
    private String documento;
    /** Número de celular del cliente. */
    private String celular;
    /** Monto a agregar al saldo de la billetera. */
    private BigDecimal valor;

}
