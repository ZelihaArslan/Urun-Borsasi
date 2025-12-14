package edu.microservice.tahilSystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                // Statik kaynaklar
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                
                // Blog Yönetim İşlemleri (ÖNCE BUNLAR GELMELİ)
                .requestMatchers("/blog/new", "/blog/save", "/blog/edit/**", "/blog/delete/**").authenticated()
                
                // Blog Okuma İşlemleri (SONRA BU)
                .requestMatchers("/blog", "/blog/**").permitAll()
                
                // Diğer Herkese Açık Sayfalar
                .requestMatchers("/", "/piyasalar", "/about", "/contact", "/grain/**").permitAll()
                .requestMatchers("/register", "/login").permitAll()
                
                // Geri kalan her şey
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/piyasalar", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}
