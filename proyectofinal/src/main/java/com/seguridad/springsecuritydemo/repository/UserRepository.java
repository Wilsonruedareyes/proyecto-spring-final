package com.seguridad.springsecuritydemo.repository;

import com.seguridad.springsecuritydemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA creará automáticamente una consulta para buscar un usuario por su email.
    // Lo necesitaremos para el proceso de login.
    Optional<User> findByEmail(String email);

}