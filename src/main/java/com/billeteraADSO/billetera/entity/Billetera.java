package com.billeteraADSO.billetera.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Entidad que representa la billetera digital de un cliente.
 * Cada cliente tiene una única billetera (relación uno a uno)
 * que almacena su saldo disponible.
 */
@Entity
@Data
@Table
public class Billetera {

    /**
     * Identificador único de la billetera generado automáticamente.
     */
     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)     
     private Long id;   
       
    /**
     * Cliente propietario de esta billetera. Relación uno a uno.
     */
     @OneToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "cliente_id")     
     private Cliente cliente;  

    /**
     * Saldo disponible en la billetera. Por defecto inicia en cero.
     */
     @Column(precision = 15, scale = 2, nullable = false)     
     private BigDecimal saldo = BigDecimal.ZERO; 

    
}
