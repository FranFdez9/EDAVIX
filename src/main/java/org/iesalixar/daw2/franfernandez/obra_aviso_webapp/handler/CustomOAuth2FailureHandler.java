package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomOAuth2FailureHandler implements AuthenticationFailureHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomOAuth2FailureHandler.class);

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception)
            throws IOException, ServletException {

        logger.error("Error OAuth2: ", exception);
        logger.error("Mensaje: {}", exception.getMessage());
        logger.error("Causa: {}", exception.getCause());

        SecurityContextHolder.clearContext();

        request.getSession().invalidate();

        request.getSession().setAttribute(
                "errorMessage",
                "Ha ocurrido un error durante la autenticación con Google o GitHub."
        );

        response.sendRedirect("/login");
    }
}