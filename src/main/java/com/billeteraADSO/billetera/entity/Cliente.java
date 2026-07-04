package com.billeteraADSO.billetera.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Entidad que representa un cliente registrado en el sistema.
 * Cada cliente tiene un documento único como identificación,
 * ademas de nombres, email y celular para contacto.
 */
@Entity
@Data
@Table
public class Cliente {

    /**
     * Identificador único del cliente generado automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Número de documento de identidad del cliente. Es único y obligatorio.
     */
    @Column(unique = true, nullable = false)
    private String documento;

    /**
     * Nombres completos del cliente. Es obligatorio.
     */
    @Column(nullable = false)
    private String nombres;

    /**
     * Correo electrónico del cliente. Es obligatorio.
     */
    @Column(nullable = false)
    private String email;

    /**
     * Número de celular del cliente. Es obligatorio.
     */
    @Column(nullable = false)
    private String celular;

}
