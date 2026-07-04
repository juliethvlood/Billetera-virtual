package com.billeteraADSO.billetera.dto;

import java.math.BigDecimal;

import com.billeteraADSO.billetera.entity.Billetera;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta que contiene el saldo de la billetera y el nombre del cliente.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultarSaldoResponseDTO {

    /** Saldo actual de la billetera, por defecto cero. */
    private BigDecimal saldo = BigDecimal.ZERO;
    /** Nombre completo del titular de la billetera. */
    private String nombre;

}
