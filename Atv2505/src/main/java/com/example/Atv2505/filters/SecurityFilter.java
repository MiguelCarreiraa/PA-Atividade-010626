package com.example.Atv2505.filters;


import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;

@Controller //Serve para indicar que essa classe sera como um componente controlador na arquitetura MVC
@EnableWebSecurity // Serve para habilitar os recursos de segurança web do Spring Security na aplicação
public class SecurityFilter {

    @Bean // Serve para o Spring gerenciar a configuração no inicio do sistema
    public SecurityFilterChain securityFilterChain(HttpSecurity htpp){
        return htpp.csrf( csrf -> csrf.disable())
                .sessionManagement( session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.GET, "/produtos").permitAll())
                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.POST,"/produtos").permitAll())
                .build();
    }
}
