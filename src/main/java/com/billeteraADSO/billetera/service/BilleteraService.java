package com.billeteraADSO.billetera.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.billeteraADSO.billetera.dto.ConfirmarPagoRequestDTO;
import com.billeteraADSO.billetera.dto.ConsultarSaldoRequestDTO;
import com.billeteraADSO.billetera.dto.ConsultarSaldoResponseDTO;
import com.billeteraADSO.billetera.dto.IniciarPagoRequestDTO;
import com.billeteraADSO.billetera.dto.IniciarPagoResponseDTO;
import com.billeteraADSO.billetera.dto.MessageResponseDTO;
import com.billeteraADSO.billetera.dto.RecargaRequestDTO;
import com.billeteraADSO.billetera.dto.StandardResponse;
import com.billeteraADSO.billetera.entity.Billetera;
import com.billeteraADSO.billetera.entity.Cliente;
import com.billeteraADSO.billetera.entity.TransaccionPendiente;
import com.billeteraADSO.billetera.enums.EstadoTransaccion;
import com.billeteraADSO.billetera.repository.BilleteraRepository;
import com.billeteraADSO.billetera.repository.ClienteRepository;
import com.billeteraADSO.billetera.repository.TransaccionPendienteRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Servicio para gestionar operaciones de la billetera (recarga, pago, confirmación, consulta de saldo).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BilleteraService {

    private final ClienteRepository clienteRepository;
    private final BilleteraRepository billeteraRepository;
    private final TransaccionPendienteRepository transaccionPendienteRepository;
    private final EmailService emailService;

    /**
     * Recarga saldo a la billetera de un cliente.
     *
     * @param recargaRequestDTO datos de la recarga (documento, celular, valor)
     * @return respuesta estándar con la billetera actualizada o un error si el cliente no existe
     */
    public StandardResponse<Billetera> recargarSaldo(RecargaRequestDTO recargaRequestDTO) {

        Optional<Cliente> cliente = clienteRepository.findByDocumento(recargaRequestDTO.getDocumento());

        if (cliente.isEmpty()) {
            return StandardResponse.error("01", "Cliente no registrado");
        }

        Billetera billetera = billeteraRepository.findByCliente(cliente.get());

        if (billetera == null) {
            return StandardResponse.error("02", "La billetera no existe. Registre al cliente nuevamente.");
        }

        if (!billetera.getCliente().getCelular().equals(recargaRequestDTO.getCelular())) {

            return StandardResponse.error("02", "No se puede recargar dinero a la misma billetera");
        }

        billetera.setSaldo(billetera.getSaldo().add(recargaRequestDTO.getValor()));

        billeteraRepository.save(billetera);

        log.info("Saldo cargado a cliente {} con valor {}", cliente.get().getDocumento(), billetera.getSaldo());

        return StandardResponse.ok(billetera);

    }

    /**
     * Inicia un proceso de pago generando un token y enviándolo por email al cliente.
     *
     * @param request datos del pago (documento, celular, valor)
     * @return respuesta estándar con el sessionId del pago o un error si el saldo es insuficiente
     */
    public StandardResponse<IniciarPagoResponseDTO> pago(IniciarPagoRequestDTO request) {

        Optional<Cliente> cliente = clienteRepository.findByDocumentoAndCelular(request.getDocumento(),
                request.getCelular());

        if (cliente.isEmpty()) {
            return StandardResponse.error("01", "Cliente no registrado");
        }

        Billetera billetera = billeteraRepository.findByCliente(cliente.get());

        if (billetera == null) {
            return StandardResponse.error("02", "La billetera no existe. Registre al cliente nuevamente.");
        }

        if (billetera.getSaldo().compareTo(request.getValor()) < 0) {

            return StandardResponse.SaldoInsuficiente();

        }

        String token = String.format("%06d", new Random().nextInt(999999));
        String sessionId = UUID.randomUUID().toString();

        TransaccionPendiente transaccionPendiente = new TransaccionPendiente();

        transaccionPendiente.setCliente(cliente.get());
        transaccionPendiente.setValor(request.getValor());
        transaccionPendiente.setToken(token);
        transaccionPendiente.setSessionId(sessionId);
        transaccionPendiente.setExpiracion(LocalDateTime.now().plusMinutes(2));
        transaccionPendiente.setEstado(EstadoTransaccion.PENDIENTE);

        transaccionPendienteRepository.save(transaccionPendiente);

        try {
            emailService.enviarToken(cliente.get().getEmail(), token);
        } catch (RuntimeException e) {
            log.error("No se pudo enviar el correo a {}: {}", cliente.get().getEmail(), e.getMessage());
            return StandardResponse.error("04", e.getMessage());
        }

        log.info("Token enviado a cliente {} | sessionId: {}", cliente.get().getDocumento(),
                transaccionPendiente.getSessionId());

        IniciarPagoResponseDTO iniciarPagoResponseDTO = new IniciarPagoResponseDTO();
        iniciarPagoResponseDTO.setSessionId(sessionId);
        iniciarPagoResponseDTO.setMensaje("Se ha enviado un código de confirmación a su email");

        return StandardResponse.ok(iniciarPagoResponseDTO);

    }

    /**
     * Confirma un pago validando el token, sessionId y saldo disponible.
     *
     * @param requestDTO datos de confirmación (sessionId, token)
     * @return respuesta estándar con mensaje de éxito o error según la validación
     */
    public StandardResponse<MessageResponseDTO> confirmarPago(ConfirmarPagoRequestDTO requestDTO) {

        Optional<TransaccionPendiente> transaccionPendiente = transaccionPendienteRepository
                .findBySessionId(requestDTO.getSessionId());

        if (transaccionPendiente == null) {
            return StandardResponse.error("01", "Transaccion no encontrada");
        }

        if (transaccionPendiente.get().getEstado() != EstadoTransaccion.PENDIENTE) {
            return StandardResponse.error("02", "Transaccion ya completada");
        }

        if (transaccionPendiente.get().getExpiracion().isBefore(LocalDateTime.now())) {
            return StandardResponse.error("03", "Transaccion expirada");
        }

        if (!transaccionPendiente.get().getToken().equals(requestDTO.getToken())) {
            return StandardResponse.error("04", "Token incorrecto");
        }

        Billetera billetera = billeteraRepository.findByCliente(transaccionPendiente.get().getCliente());
        if (billetera == null) {
            return StandardResponse.error("05", "No se encontro la billetera");
        }
        if (billetera.getSaldo().compareTo(transaccionPendiente.get().getValor()) < 0) {
            return StandardResponse.SaldoInsuficiente();
        }

        billetera.setSaldo(billetera.getSaldo().subtract(transaccionPendiente.get().getValor()));

        transaccionPendiente.get().setEstado(EstadoTransaccion.COMPLETADA);

        billeteraRepository.save(billetera);
        transaccionPendienteRepository.save(transaccionPendiente.get());

        return StandardResponse.ok(new MessageResponseDTO("Transaccion completada con exito"));

    }

    /**
     * Consulta el saldo actual de la billetera de un cliente.
     *
     * @param requestDTO datos de consulta (documento, celular)
     * @return respuesta estándar con el saldo y nombre del cliente o un error si no existe
     */
    public StandardResponse<ConsultarSaldoResponseDTO> consultarSaldo(ConsultarSaldoRequestDTO requestDTO) {

        Optional<Cliente> cliente = clienteRepository.findByDocumento(requestDTO.getDocumento());

        if (cliente.isEmpty()) {
            return StandardResponse.error("01", "Cliente no registrado");
        }

        Billetera billetera = billeteraRepository.findByCliente(cliente.get());

        if (billetera == null) {
            return StandardResponse.error("02", "La billetera no existe. Registre al cliente nuevamente.");
        }

        if (!billetera.getCliente().getCelular().equals(requestDTO.getCelular())) {

            return StandardResponse.error("03", "No se puede consultar el saldo de la billetera");

        }
        ConsultarSaldoResponseDTO consultarSaldoResponseDTO = new ConsultarSaldoResponseDTO();
        consultarSaldoResponseDTO.setSaldo(billetera.getSaldo());
        consultarSaldoResponseDTO.setNombre(cliente.get().getNombres());

        return StandardResponse.ok(consultarSaldoResponseDTO);

    }

}

/*
 * public StandardResponse<Billetera> retirarSaldo(String documento, BigDecimal
 * valor) {
 * 
 * Optional<Cliente> cliente = clienteRepository.findByDocumento(documento);
 * 
 * if (cliente.isEmpty()) {
 * return StandardResponse.error("01", "Cliente no registrado");
 * }
 * 
 * Billetera billetera = cliente.get().;
 * billetera.setSaldo(billetera.getSaldo().subtract(valor));
 * 
 * billeteraRepository.save(billetera);
 * 
 * log.info("Saldo retirado a cliente {} con valor {}",
 * cliente.get().getDocumento(), valor);
 * 
 * return StandardResponse.ok(billetera);
 * 
 * }
 */
