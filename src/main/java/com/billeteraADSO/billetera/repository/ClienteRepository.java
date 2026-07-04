package com.billeteraADSO.billetera.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billeteraADSO.billetera.entity.Cliente;

/**
 * Repositorio JPA para la entidad Cliente.
 * Proporciona metodos de acceso a datos para la tabla de clientes.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Busca un cliente por su numero de documento y numero de celular.
     *
     * @param documento Numero de documento del cliente
     * @param celular   Numero de celular del cliente
     * @return Optional con el cliente encontrado, o vacio si no existe
     */
    Optional<Cliente> findByDocumentoAndCelular(String documento, String celular);

    /**
     * Busca un cliente por su numero de documento.
     *
     * @param documento Numero de documento del cliente
     * @return Optional con el cliente encontrado, o vacio si no existe
     */
    Optional<Cliente> findByDocumento(String documento);

}
