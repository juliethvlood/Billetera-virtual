package com.billeteraADSO.billetera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para enviar un correo electrónico a través de la API de Mailgun.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailRequestDTO {
    /** Dirección de correo del remitente. */
    private String from;
    /** Dirección de correo del destinatario. */
    private String to;
    /** Asunto del correo. */
    private String subject;
    /** Cuerpo del correo en texto plano. */
    private String text;
}
