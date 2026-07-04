package com.billeteraADSO.billetera.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para consultar el saldo actual de la billetera de un cliente.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultarSaldoRequestDTO {

    /** Número de documento del cliente. */
    private String documento;
    /** Número de celular del cliente. */
    private String celular;
    
}
