package com.billeteraADSO.billetera.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billeteraADSO.billetera.dto.ConfirmarPagoRequestDTO;
import com.billeteraADSO.billetera.dto.ConsultarSaldoRequestDTO;
import com.billeteraADSO.billetera.dto.ConsultarSaldoResponseDTO;
import com.billeteraADSO.billetera.dto.IniciarPagoRequestDTO;
import com.billeteraADSO.billetera.dto.IniciarPagoResponseDTO;
import com.billeteraADSO.billetera.dto.MessageResponseDTO;
import com.billeteraADSO.billetera.dto.RecargaRequestDTO;
import com.billeteraADSO.billetera.dto.StandardResponse;
import com.billeteraADSO.billetera.entity.Billetera;
import com.billeteraADSO.billetera.service.BilleteraService;

import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para operaciones de la billetera digital.
 * Proporciona endpoints para recargar saldo, iniciar y confirmar pagos,
 * y consultar el saldo disponible.
 */
@RestController
@RequestMapping("/billetera")
@RequiredArgsConstructor
public class BilleteraController {

    private final BilleteraService billeteraService;

    /**
     * Recarga saldo a la billetera de un cliente.
     *
     * @param recargaRequestDTO Datos de la recarga (documento, celular, valor)
     * @return Respuesta estandarizada con los datos actualizados de la billetera
     */
    @PostMapping("/recargar")
    public ResponseEntity<StandardResponse<StandardResponse<Billetera>>> cargarSaldo(
            @RequestBody RecargaRequestDTO recargaRequestDTO) {

        StandardResponse<Billetera> response = billeteraService.recargarSaldo(recargaRequestDTO);

        return ResponseEntity.ok(StandardResponse.ok(response));

    }

    /**
     * Inicia un proceso de pago generando un token de confirmacion
     * que es enviado al correo electronico del cliente.
     *
     * @param request Datos para iniciar el pago (documento, celular, valor)
     * @return Respuesta estandarizada con el sessionId y mensaje de confirmacion
     */
    @PostMapping("/pago")
    public ResponseEntity<StandardResponse<IniciarPagoResponseDTO>> iniciarPago(
            @RequestBody IniciarPagoRequestDTO request) {

        StandardResponse<IniciarPagoResponseDTO> response = billeteraService.pago(request);

        return ResponseEntity.ok(response);

    }

    /**
     * Confirma un pago validando el token y sessionId generados
     * en el proceso de iniciarPago.
     *
     * @param request Datos de confirmacion (sessionId, token)
     * @return Respuesta estandarizada con mensaje de resultado de la operacion
     */
    @PostMapping("/confirmar")
    public ResponseEntity<StandardResponse<MessageResponseDTO>> confirmarPago(
            @RequestBody ConfirmarPagoRequestDTO request) {

        StandardResponse<MessageResponseDTO> response = billeteraService.confirmarPago(request);

        return ResponseEntity.ok(response);

    }

    /**
     * Consulta el saldo disponible en la billetera de un cliente.
     *
     * @param request Datos del cliente (documento, celular)
     * @return Respuesta estandarizada con el saldo y nombre del cliente
     */
    @GetMapping()
    public ResponseEntity<StandardResponse<ConsultarSaldoResponseDTO>> consultarSaldo(
            @RequestBody ConsultarSaldoRequestDTO request) {

        StandardResponse<ConsultarSaldoResponseDTO> response = billeteraService.consultarSaldo(request);

        return ResponseEntity.ok(response);

    }

}
