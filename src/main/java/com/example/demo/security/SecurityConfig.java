package com.example.demo.security;

import com.example.demo.service.UserDetailsServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import javax.sql.DataSource;
import com.example.demo.service.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

    private UserDetailsServiceImpl userDetailsServiceImpl;




    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .formLogin( fl->fl.loginPage("/login").defaultSuccessUrl("/").permitAll())


                .csrf(csrf->csrf.ignoringRequestMatchers("/h2-console/**"))

               .authorizeHttpRequests(ar -> ar

                        .requestMatchers("/webjars/**", "/h2-console/**").permitAll()

                        .requestMatchers("/user/**").hasRole("USER")
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )

                .headers(headers->headers.frameOptions(frameOptions->frameOptions.disable()))
                .exceptionHandling(eh -> eh.accessDeniedPage("/notAuthorized"))
                .userDetailsService(userDetailsServiceImpl)
                .build();
    }
}