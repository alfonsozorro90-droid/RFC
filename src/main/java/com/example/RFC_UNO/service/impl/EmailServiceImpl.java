package com.example.RFC_UNO.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.RFC_UNO.service.EmailService;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl
        implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void enviarCorreoHtml(
            String destino,
            String asunto,
            String contenidoHtml) {

        try {

            MimeMessage mensaje =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            mensaje,
                            true);

            helper.setTo(destino);

            helper.setSubject(asunto);

            helper.setText(
                    contenidoHtml,
                    true);

            mailSender.send(mensaje);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}