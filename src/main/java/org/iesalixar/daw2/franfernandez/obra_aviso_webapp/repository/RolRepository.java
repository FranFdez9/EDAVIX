package org.iesalixar.daw2.franfernandez.obra_aviso_webapp.repository;

import org.iesalixar.daw2.franfernandez.obra_aviso_webapp.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {

    Optional<Rol> findByNombre(String nombre);
}
