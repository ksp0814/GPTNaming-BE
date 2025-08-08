package com.example.naming.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // 테스트용 CSRF 비활성화
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/naming/**").permitAll() // 인증 없이 허용
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); // 기본 HTTP 인증 (필요시)

        return http.build();
    }
}
