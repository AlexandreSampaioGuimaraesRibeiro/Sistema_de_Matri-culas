package com.universidade.matriculas.config;

import com.universidade.matriculas.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
            .cors(Customizer.withDefaults())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(e -> e.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
            .authorizeHttpRequests(a -> a
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers("/api/auth/**").permitAll()
                // leitura de cursos/disciplinas: qualquer usuário logado; alteração: só secretaria
                .requestMatchers(HttpMethod.GET, "/api/cursos/**", "/api/disciplinas/**").authenticated()
                .requestMatchers("/api/cursos/**", "/api/disciplinas/**").hasRole("SECRETARIA")
                .requestMatchers("/api/alunos/**", "/api/professores", "/api/semestres/**").hasRole("SECRETARIA")
                .requestMatchers("/api/professores/minhas-ofertas").hasRole("PROFESSOR")
                .requestMatchers("/api/ofertas/*/alunos").hasRole("PROFESSOR")
                .requestMatchers("/api/ofertas").hasAnyRole("ALUNO", "SECRETARIA")
                .requestMatchers("/api/matriculas/**").hasRole("ALUNO")
                .anyRequest().authenticated())
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
