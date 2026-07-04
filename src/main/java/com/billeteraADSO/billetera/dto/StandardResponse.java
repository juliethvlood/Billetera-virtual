package com.billeteraADSO.billetera.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

/**
 * Envoltura genérica para todas las respuestas de la API.
 * Proporciona un formato estandarizado con indicador de éxito,
 * código de error, mensaje y datos opcionales.
 *
 * @param <T> tipo de los datos incluidos en la respuesta
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandardResponse<T> {
    /** Indica si la operación fue exitosa. */
    private boolean success;

    /** Código de error de la aplicación (ej. "00" éxito, "01" cliente no encontrado). */
    @JsonProperty("cod_error")
    private String codError;

    /** Descripción legible del error o mensaje de éxito. */
    @JsonProperty("message_error")
    private String messageError;

    /** Datos de la respuesta, puede ser {@code null} en errores. */
    private T data;

    /**
     * Crea una respuesta exitosa con código "00" y los datos proporcionados.
     *
     * @param <T>  tipo de los datos
     * @param data datos a incluir en la respuesta
     * @return {@code StandardResponse} con {@code success = true}
     */
    public static <T> StandardResponse<T> ok(T data) {
        return new StandardResponse<>(true, "00", "Operación exitosa", data);
    }

    /**
     * Crea una respuesta de error con el código y mensaje indicados.
     *
     * @param <T>          tipo de los datos (siempre {@code null})
     * @param codError     código de error de la aplicación
     * @param messageError descripción legible del error
     * @return {@code StandardResponse} con {@code success = false}
     */
    public static <T> StandardResponse<T> error(String codError, String messageError) {
        return new StandardResponse<>(false, codError, messageError, null);
    }

    /**
     * Crea una respuesta de saldo insuficiente con código "03".
     *
     * @param <T> tipo de los datos (siempre {@code null})
     * @return {@code StandardResponse} con {@code success = true} (bug conocido)
     */
    public static <T> StandardResponse<T> SaldoInsuficiente() {
        return new StandardResponse<>(true, "03", "Saldo insuficiente", null);
    }

}
