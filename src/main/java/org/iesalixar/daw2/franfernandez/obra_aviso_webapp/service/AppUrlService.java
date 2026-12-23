package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.service;

import java.util.Map;

public interface AppUrlService {

    String buildResetUrl(String rawToken);

    String buildUrl(String path, Map<String, String> queryParams);
}
