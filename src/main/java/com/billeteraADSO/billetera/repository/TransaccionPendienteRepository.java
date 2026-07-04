package com.billeteraADSO.billetera.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billeteraADSO.billetera.entity.TransaccionPendiente;

/**
 * Repositorio JPA para la entidad TransaccionPendiente.
 * Proporciona metodos de acceso a datos para las transacciones
 * pendientes de confirmacion.
 */
@Repository
public interface TransaccionPendienteRepository extends JpaRepository<TransaccionPendiente, Long> {

    /**
     * Busca una transaccion pendiente por su sessionId.
     *
     * @param sessionId Identificador unico de sesion generado al iniciar el pago
     * @return Optional con la transaccion encontrada, o vacio si no existe
     */
    Optional<TransaccionPendiente> findBySessionId(String sessionId);
    
}

