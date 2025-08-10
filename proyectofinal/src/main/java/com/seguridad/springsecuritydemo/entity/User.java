package com.seguridad.springsecuritydemo.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "users") // Le decimos que la tabla en la BD se llamará "users"
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 64) // Longitud para contraseñas encriptadas con BCrypt
    private String password;

    // Relación Muchos a Muchos con la entidad Role
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
        name = "user_roles", // Nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "user_id"), // Columna que referencia a esta entidad (User)
        inverseJoinColumns = @JoinColumn(name = "role_id") // Columna que referencia a la otra entidad (Role)
    )
    private Set<Role> roles;

    // --- Getters y Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}