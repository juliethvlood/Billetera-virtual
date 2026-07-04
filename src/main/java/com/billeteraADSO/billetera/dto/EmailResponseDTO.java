package com.billeteraADSO.billetera.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta devuelta por la API de Mailgun después de enviar un correo.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class EmailResponseDTO {
    /** Identificador del mensaje en Mailgun. */
    @JsonProperty("id")
    private String id;
    /** Mensaje de respuesta de Mailgun (ej. "Queued. Thank you."). */
    @JsonProperty("message")
    private String message;
}
