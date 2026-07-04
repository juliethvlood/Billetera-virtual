package com.billeteraADSO.billetera.intercom;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.billeteraADSO.billetera.dto.EmailResponseDTO;

/**
 * Cliente Feign declarativo para la API de Mailgun.
 * Permite el envio de correos electronicos a traves del servicio
 * de Mailgun utilizando autenticacion Basic Auth.
 */
@FeignClient(
    name = "mailgun-client",
    url = "${mailgun.base-url}"
)
public interface MailgunIntercom {

    /**
     * Envia un correo electronico a traves de la API de Mailgun.
     *
     * @param authorization Cabecera de autenticacion Basic Auth (Base64)
     * @param domain        Dominio de Mailgun configurado para el envio
     * @param form          Mapa con los parametros del mensaje (from, to, subject, text)
     * @return Respuesta de Mailgun con el identificador del mensaje enviado
     */
    @PostMapping(
        value = "/{domain}/messages",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    EmailResponseDTO enviarCorreo(
        @RequestHeader("Authorization") String authorization,
        @PathVariable("domain") String domain,
        MultiValueMap<String, String> form
    );
}
