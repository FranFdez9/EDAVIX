package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.service;

public interface PasswordResetService {

    void requestPasswordReset(String email, String requestIp, String userAgent);

    void resetPassword(String rawToken, String newPassword);
}
