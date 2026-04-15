package bcs.com.shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Profile("!test")
@Configuration
//@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)  // H2 + REST
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/h2-console/**",
                                "/swagger-ui/**",
                                "/api-docs/**"
                        ).permitAll()
                        // H2 Console
                        .requestMatchers("/h2-console/**").permitAll()

                        // Deine API (z. B. User)
                        .requestMatchers("/api/v1/users/**").permitAll()

                        // alles andere absichern
                        .anyRequest().authenticated()
                    //  .anyRequest().permitAll()
                        // Login deaktivieren (reines API-Projekt)
                )
                        .httpBasic(Customizer.withDefaults());


        return http.build();
    }
}
