
package com.billeteraADSO.billetera.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para iniciar un pago desde la billetera de un cliente.
 * Se envía un token de confirmación al correo del cliente.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IniciarPagoRequestDTO {

    /** Número de documento del cliente. */
    private String documento;
    /** Número de celular del cliente. */
    private String celular;
    /** Monto de la transacción a debitar de la billetera. */
    private BigDecimal valor;

}