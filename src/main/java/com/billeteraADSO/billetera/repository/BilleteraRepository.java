package com.billeteraADSO.billetera.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.billeteraADSO.billetera.entity.Billetera;
import com.billeteraADSO.billetera.entity.Cliente;

/**
 * Repositorio JPA para la entidad Billetera.
 * Proporciona metodos de acceso a datos para la tabla de billeteras.
 */
@Repository
public interface BilleteraRepository extends JpaRepository<Billetera, Long> {

    /**
     * Busca la billetera asociada a un cliente.
     *
     * @param cliente Cliente al que pertenece la billetera
     * @return Billetera del cliente, o null si no existe
     */
    Billetera findByCliente(Cliente cliente);

    /**
     * Busca la billetera asociada al numero de celular del cliente.
     *
     * @param celular Numero de celular del cliente
     * @return Billetera del cliente, o null si no existe
     */
    @Query("SELECT b FROM Billetera b WHERE b.cliente.celular = :celular")
    Billetera findByCelular(String celular);

}
