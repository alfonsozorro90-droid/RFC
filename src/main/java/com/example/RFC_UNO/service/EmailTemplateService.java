package com.example.RFC_UNO.service;

import com.example.RFC_UNO.entity.RFC;

public interface EmailTemplateService {

    String generarCorreoNuevoRFC(RFC rfc);

    String generarCorreoAprobado(RFC rfc);

    String generarCorreoRechazado(RFC rfc);
}