package com.billeteraADSO.billetera.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * DTO de solicitud para registrar un nuevo cliente y crear su billetera.
 */
@Data
@Table
public class ClienteRequestDTO {

    /** Número de documento único (identificador del cliente). */
    @Column(unique = true, nullable = false)
    private String documento; 

    /** Nombre completo del cliente. */
    @Column(nullable = false) 
    private String nombres; 

    /** Correo electrónico para notificaciones y envío de token de pago. */
    @Column(nullable = false) 
    private String email; 

    /** Número de celular usado para verificación de transacciones. */
    @Column(nullable = false) 
    private String celular; 
    
}
