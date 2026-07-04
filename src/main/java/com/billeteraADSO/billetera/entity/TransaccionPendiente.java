package com.billeteraADSO.billetera.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

import com.billeteraADSO.billetera.enums.EstadoTransaccion;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Entidad que representa una transacción de pago pendiente de confirmación.
 * Almacena el identificador de sesión, el token de verificación enviado
 * al cliente, el valor, la expiración y el estado de la transacción.
 */
@Entity
@Data
@Table
public class TransaccionPendiente {

    /**
     * Identificador único de la transacción pendiente generado automáticamente.
     */
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)     
    private Long id;   

    /**
     * Identificador único de sesión para esta transacción.
     * Se genera automáticamente como UUID antes de persistir.
     */
    @Column(nullable = false, unique = true)     
    private String sessionId;     
    
    /**
     * Token de verificación de 6 dígitos generado aleatoriamente.
     * Se envía al cliente para confirmar el pago.
     */
    @Column(nullable = false) 
    private String token = String.format("%06d", new Random().nextInt(999999));  

    /**
     * Monto de la transacción pendiente.
     */
    @Column(nullable = false, precision = 15, scale = 2)     
    private BigDecimal valor; 

    /**
     * Cliente asociado a esta transacción pendiente.
     */
    @ManyToOne(fetch = FetchType.LAZY)     
    private Cliente cliente;   

    /**
     * Fecha y hora de expiración de la transacción pendiente.
     */
    @Column(nullable = false)
    private LocalDateTime expiracion;     
    
    /**
     * Estado actual de la transacción: PENDIENTE, COMPLETADA o EXPIRADA.
     */
    @Enumerated(EnumType.STRING)     
    private EstadoTransaccion estado;
    
    /**
     * Método ejecutado antes de persistir la entidad por primera vez.
     * Garantiza la generación de un UUID único para el producto.
     */
    @PrePersist
    public void initializeUuid() {
        if (this.sessionId == null) {
            this.setSessionId(UUID.randomUUID().toString());
        }
    }
}
