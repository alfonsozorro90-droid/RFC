package com.example.RFC_UNO.service;

public interface EmailService {

    void enviarCorreoHtml(

            String destino,

            String asunto,

            String contenidoHtml
    );
}