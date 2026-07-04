package com.billeteraADSO.billetera.dto;

/**
 * DTO simple para transportar un mensaje de texto en el cuerpo de la respuesta.
 */
public class MessageResponseDTO {

    /** Texto del mensaje de respuesta. */
    private String message;

    public MessageResponseDTO(String message) {
        this.message = message;
    }

}
