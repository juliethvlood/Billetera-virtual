package com.billeteraADSO.billetera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para confirmar un pago con el token enviado por email.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfirmarPagoRequestDTO {

    /** Session ID obtenido del paso de iniciar pago. */
    private String sessionId;
    /** Token enviado al correo del cliente para verificación del pago. */
    private String token;

}
