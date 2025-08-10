package com.ejemplo.proyectofinal;

import com.seguridad.springsecuritydemo.entity.Role;
import com.seguridad.springsecuritydemo.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

// Anotaciones clave para que Spring encuentre todos tus paquetes
@SpringBootApplication
@ComponentScan(basePackages = {"com.seguridad.springsecuritydemo", "com.ejemplo.proyectofinal"})
@EntityScan(basePackages = {"com.seguridad.springsecuritydemo.entity"})
@EnableJpaRepositories(basePackages = {"com.seguridad.springsecuritydemo.repository"})
public class ProyectofinalApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProyectofinalApplication.class, args);
    }

    // Este Bean crea los roles "ROLE_USER" y "ROLE_ADMIN" al iniciar la aplicación si no existen
    @Bean
    CommandLineRunner run(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.findByName("ROLE_USER").isEmpty()) {
                roleRepository.save(new Role("ROLE_USER"));
            }
            if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
                roleRepository.save(new Role("ROLE_ADMIN"));
            }
        };
    }
}