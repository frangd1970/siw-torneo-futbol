package it.uniroma3.siw.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Herramienta para encriptar contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Reglas de acceso
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Rutas públicas: Ver torneos, equipos, pantalla de login y registro
                .requestMatchers("/", "/tornei", "/squadre", "/login", "/registro", "/css/**", "/js/**").permitAll()
                
                // Rutas exclusivas de ADMIN (añadir resultados, crear torneos...)
                .requestMatchers("/admin/**").hasRole("ADMIN")
                
                // Rutas exclusivas de USER (añadir comentarios...)
                .requestMatchers("/user/**").hasRole("USER")
                
                // Cualquier otra cosa, te pide login
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")           // Pantalla de login
                .defaultSuccessUrl("/", true)  // Si entra bien, va a la pantalla principal
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .permitAll()
            )
            // Desactivamos CSRF temporalmente para que React y la API no den problemas luego
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}