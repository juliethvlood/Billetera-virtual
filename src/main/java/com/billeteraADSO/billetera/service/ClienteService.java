package com.billeteraADSO.billetera.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.billeteraADSO.billetera.dto.ClienteRequestDTO;
import com.billeteraADSO.billetera.dto.StandardResponse;
import com.billeteraADSO.billetera.entity.Billetera;
import com.billeteraADSO.billetera.entity.Cliente;
import com.billeteraADSO.billetera.repository.BilleteraRepository;
import com.billeteraADSO.billetera.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Servicio para gestionar el registro de clientes y creación de billeteras.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final BilleteraRepository billeteraRepository;

    /**
     * Registra un nuevo cliente y crea su billetera con saldo cero.
     *
     * @param clienteRequestDTO datos del cliente a registrar (documento, nombres, email, celular)
     * @return respuesta estándar con el cliente registrado o un error si ya existe
     */
    public StandardResponse<Cliente> registre(ClienteRequestDTO clienteRequestDTO) {

        Optional<Cliente> fin = clienteRepository.findByDocumentoAndCelular(clienteRequestDTO.getDocumento(),
                clienteRequestDTO.getCelular());

        if (fin.isPresent()) {
            return StandardResponse.error("01", "Cliente ya registrado");
        }
        Cliente cliente = new Cliente();

        cliente.setDocumento(clienteRequestDTO.getDocumento());
        cliente.setNombres(clienteRequestDTO.getNombres());
        cliente.setEmail(clienteRequestDTO.getEmail());
        cliente.setCelular(clienteRequestDTO.getCelular());

        clienteRepository.save(cliente);

        Billetera billetera = new Billetera();
        billetera.setCliente(cliente);
        billetera.setSaldo(BigDecimal.ZERO);

        billeteraRepository.save(billetera);

        log.info("Cliente registrado con documento: {}", cliente.getDocumento());

        return new StandardResponse<>(true, "00", "Cliente registrado exitosamente", cliente);

    }

}
