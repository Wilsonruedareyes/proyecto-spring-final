package com.seguridad.springsecuritydemo;

import com.seguridad.springsecuritydemo.entity.Role;
import com.seguridad.springsecuritydemo.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringSecurityDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityDemoApplication.class, args);
    }

    // Este Bean se ejecuta automáticamente justo después de que la aplicación arranca.
    // Su propósito es verificar si los roles existen en la BD y, si no, los crea.
    @Bean
    CommandLineRunner run(RoleRepository roleRepository) {
        return args -> {
            // Si no encuentra el rol "ROLE_USER", lo crea.
            if (roleRepository.findByName("ROLE_USER").isEmpty()) {
                roleRepository.save(new Role("ROLE_USER"));
            }
            // Si no encuentra el rol "ROLE_ADMIN", lo crea.
            if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
                roleRepository.save(new Role("ROLE_ADMIN"));
            }
        };
    }
}