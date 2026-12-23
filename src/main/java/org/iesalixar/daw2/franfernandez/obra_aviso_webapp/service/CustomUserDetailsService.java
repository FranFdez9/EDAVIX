package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.service;

import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.entity.Usuario;
import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.repository.UsuarioRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

/**
 * Servicio de Spring Security encargado de cargar un usuario desde base de datos
 * a partir del identificador introducido en el login.
 *
 * <p><b>Nota:</b> En este proyecto el "username" que introduce el usuario es el <b>email</b>,
 * por lo que se busca el usuario por {@code email} en la tabla {@code usuario}.</p>
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Carga los detalles de autenticación/autorización del usuario a partir del "username".
     *
     * @param username email introducido en el formulario de login.
     * @return {@link UserDetails} que Spring Security usará para autenticar y autorizar.
     * @throws UsernameNotFoundException si no existe un usuario con ese email.
     */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        log.debug("Entrando en loadUserByUsername(username={})", username);

        final String email = username;

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("No se encontró usuario con email={}", email);
                    return new UsernameNotFoundException(
                            "Usuario no encontrado: " + email
                    );
                });

        // Construimos el UserDetails de Spring Security.
        // OJO: nunca loguear contraseñas ni hashes.
        UserDetails userDetails = User
                .withUsername(usuario.getEmail())
                .password(usuario.getPasswordHash())
                .authorities(
                        usuario.getRoles().stream()
                                .map(rol -> rol.getNombre()) // ROLE_ADMINISTRADOR, ROLE_ENCARGADO...
                                .collect(Collectors.toList())
                                .toArray(new String[0])
                )
                .accountExpired(false)
                .accountLocked(!usuario.isAccountNonLocked())
                .credentialsExpired(false)
                .disabled(!usuario.isActive())
                .build();

        log.debug("Saliendo de loadUserByUsername(email={}) -> authorities={}",
                usuario.getEmail(),
                userDetails.getAuthorities().stream()
                        .map(a -> a.getAuthority())
                        .collect(Collectors.toList())
        );

        return userDetails;
    }
}
