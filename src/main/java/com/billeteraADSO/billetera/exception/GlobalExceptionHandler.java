package com.billeteraADSO.billetera.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.billeteraADSO.billetera.dto.StandardResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * Manejador global de excepciones para los controladores REST.
 * Captura y procesa las excepciones lanzadas por la aplicacion,
 * retornando respuestas estandarizadas con codigos de error.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de saldo insuficiente durante operaciones de pago.
     *
     * @param ex Excepcion de saldo insuficiente capturada
     * @return Respuesta con codigo de error 03 y estado HTTP 400
     */
    @ExceptionHandler(SaldoInsuficienteException.class)
    public ResponseEntity<StandardResponse<Object>> handleSaldoInsuficiente(SaldoInsuficienteException ex) {
        StandardResponse<Object> response = StandardResponse.error("03", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja errores de validacion en los parametros de las peticiones.
     *
     * @param ex Excepcion de validacion capturada
     * @return Respuesta con codigo de error 01 y estado HTTP 400
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardResponse<Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        StandardResponse<Object> response = StandardResponse.error("01", "Error de validación / campos requeridos");
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja excepciones de puntero nulo no controladas.
     *
     * @param ex Excepcion de puntero nulo capturada
     * @return Respuesta con codigo de error 99 y estado HTTP 500
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<StandardResponse<Object>> handleNullPointer(NullPointerException ex) {
        log.error("NullPointerException: ", ex);
        StandardResponse<Object> response = StandardResponse.error("99", "Error interno del servidor");
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Manejador generico para cualquier excepcion no capturada
     * por los manejadores especificos.
     *
     * @param ex Excepcion generica capturada
     * @return Respuesta con codigo de error 99 y estado HTTP 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<StandardResponse<Object>> handleGlobalException(Exception ex) {
        log.error("Excepción no controlada: ", ex);
        StandardResponse<Object> response = StandardResponse.error("99", "Error interno del servidor");
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}