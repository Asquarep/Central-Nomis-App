package org.nomis.central.security;

import lombok.RequiredArgsConstructor;
import org.nomis.central.config.CorsConfigurationSourceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {
    private final AuthenticationProvider authenticationProvider;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CorsConfigurationSourceImpl corsConfigurationSource;

    private static final String[] PERMIT_LIST = {"/swagger-ui.html", "/swagger-ui/**", "/swagger-ui",
             "/v3/api-docs/**", "/index.html", "/", "/static/**", "/public/**",
            "/api/v1/authenticate", "/api/v1/verify-mfa/**", "/api/v1/activate-account/**", "/resources/**"
    };


    /**
     *
     * @param http
     * @return
     * @throws Exception
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource)) //Cross-origin resource sharing (CORS)
                //.csrf(csrf -> csrf.csrfTokenRepository(csrfTokenRepository())) //Cross-Site Request Forgery (CSRF)
                .csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(request ->
                        request.requestMatchers(PERMIT_LIST
                        ).permitAll()
                                .requestMatchers("/api/**").authenticated()
                                .anyRequest()
                                .permitAll()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .headers(header-> header.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable));

        return http.build();

    }
    @Bean
    public CsrfTokenRepository csrfTokenRepository() {
        HttpSessionCsrfTokenRepository repository = new HttpSessionCsrfTokenRepository();
        repository.setHeaderName("X-XSRF-TOKEN");
        return repository;
    }


}
