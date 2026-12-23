package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.repository;

import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.entity.Usuario;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por email y carga también sus roles en la misma consulta.
     *
     * <p>Se usa {@link EntityGraph} para asegurar que la relación {@code roles}
     * esté inicializada cuando Spring Security construya las authorities.</p>
     *
     * @param email email del usuario (username real del sistema)
     * @return Optional con el usuario y sus roles; Optional.empty() si no existe
     */
    @EntityGraph(attributePaths = "roles")
    Optional<Usuario> findByEmail(String email);

    /**
     * Comprueba si existe un usuario con el email indicado.
     * Se usa en el login con OAuth2 (el email guarda el login de GitHub).
     *
     * @param email email (o login de GitHub) del usuario
     * @return true si existe; false en caso contrario
     */
    boolean existsByEmail(String email);

    /**
     * Localiza un usuario por email (ignorando mayúsculas/minúsculas).
     *
     * @param email email del usuario (usado como identificador/username del sistema).
     * @return {@link java.util.Optional} con el usuario; {@code Optional.empty()} si no existe.
     */
    Optional<Usuario> findByEmailIgnoreCase(String email);
}
