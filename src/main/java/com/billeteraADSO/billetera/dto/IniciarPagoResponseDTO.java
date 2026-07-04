package com.billeteraADSO.billetera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta devuelta después de iniciar un pago, contiene el sessionId
 * necesario para el paso de confirmación.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IniciarPagoResponseDTO {

    /** Identificador único de sesión para confirmar el pago. */
    private String sessionId;
    /** Mensaje informativo sobre el inicio del pago. */
    private String mensaje;

}
