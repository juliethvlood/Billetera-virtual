package com.billeteraADSO.billetera.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.billeteraADSO.billetera.constants.ApiConstants;
import com.billeteraADSO.billetera.dto.EmailResponseDTO;
import com.billeteraADSO.billetera.intercom.MailgunIntercom;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Servicio para envío de correos electrónicos a través de la API de Mailgun usando OpenFeign.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final MailgunIntercom mailgunIntercom;

    @Value("${mailgun.api-key}")
    private String apiKey;

    @Value("${mailgun.domain}")
    private String domain;

    @Value("${mailgun.from}")
    private String from;

    /**
     * Envía un token de confirmación al correo del destinatario.
     *
     * @param destinatario dirección de correo electrónico del destinatario
     * @param token        código de confirmación a enviar
     * @throws RuntimeException si ocurre un error al enviar el correo a través de Mailgun
     */
    public void enviarToken(String destinatario, String token) {
        String credentials = "api:" + apiKey;
        String auth = ApiConstants.BASIC_AUTH_PREFIX
            + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("from", from);
        form.add("to", destinatario);
        form.add("subject", "Código de confirmación");
        form.add("text", "Tu código es: " + token);

        try {
            EmailResponseDTO resp = mailgunIntercom.enviarCorreo(auth, domain, form);
            log.info("Correo enviado. ID: {}", resp.getId());
        } catch (FeignException e) {
            log.error("Error Feign al enviar correo: {}", e.getMessage(), e);
            throw new RuntimeException("No se pudo enviar el correo", e);
        }
    }
}
