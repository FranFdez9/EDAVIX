package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.repository.UsuarioRepository;
import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.service.CustomUserDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomOAuth2SuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    private final SecurityContextRepository securityContextRepository =
            new HttpSessionSecurityContextRepository();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String registrationId = request.getRequestURI()
                .substring(request.getRequestURI().lastIndexOf("/") + 1);

        String username;

        System.out.println("PROVEEDOR: " + registrationId);
        System.out.println("EMAIL: " + oAuth2User.getAttribute("email"));

        if ("github".equals(registrationId)) {
            username = oAuth2User.getAttribute("email");
        } else if ("google".equals(registrationId)) {
            username = oAuth2User.getAttribute("email");
        } else {
            throw new OAuth2AuthenticationException(
                    "Proveedor OAuth2 no soportado: " + registrationId
            );
        }

        if (username == null || username.isBlank()) {
            throw new OAuth2AuthenticationException(
                    "No se pudo obtener el correo electrónico del usuario."
            );
        }

        if (!usuarioRepository.existsByEmail(username)) {
            throw new OAuth2AuthenticationException(
                    "El usuario " + username + " no está registrado en el sistema."
            );
        }

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(username);

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authenticationToken);
        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(context, request, response);

        response.sendRedirect("/");
    }
}