package com.billeteraADSO.billetera.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billeteraADSO.billetera.dto.ClienteRequestDTO;
import com.billeteraADSO.billetera.dto.StandardResponse;
import com.billeteraADSO.billetera.entity.Cliente;
import com.billeteraADSO.billetera.service.ClienteService;

import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para operaciones de registro de clientes.
 * Proporciona endpoints para la creacion y gestion de clientes
 * en el sistema de billetera digital.
 */
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * Registra un nuevo cliente en el sistema y crea su billetera digital
     * con saldo inicial cero.
     *
     * @param clienteRequestDTO Datos del cliente a registrar (documento, nombres,
     *                          email, celular)
     * @return Respuesta estandarizada con los datos del cliente registrado
     */
    @PostMapping("registrar")
    public ResponseEntity<StandardResponse<StandardResponse<Cliente>>> registre(
            @RequestBody ClienteRequestDTO clienteRequestDTO) {

        StandardResponse<Cliente> response = clienteService.registre(clienteRequestDTO);

        return ResponseEntity.ok(StandardResponse.ok(response));

    }

}