package com.seguridad.springsecuritydemo.repository;

import com.seguridad.springsecuritydemo.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Método para buscar un rol por su nombre.
    Optional<Role> findByName(String name);

}