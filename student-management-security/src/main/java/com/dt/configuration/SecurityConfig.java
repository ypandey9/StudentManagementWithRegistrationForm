package com.dt.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity   // if you want @PreAuthorize etc.
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // recommended
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
          .authorizeHttpRequests(auth -> auth
              .requestMatchers("/login", "/register", "/css/**", "/js/**", "/images/**").permitAll()
              .requestMatchers("/edit/**","/add/**","/delete/**").hasRole("ADMIN")   // uses ROLE_ prefix internally
              .anyRequest().authenticated()
          )
          .formLogin(form -> form
              .loginPage("/login")          // your custom login page (optional)
              .defaultSuccessUrl("/", true)
              .permitAll()
          )
          //.csrf().disable()
          .logout(logout -> logout
              .logoutUrl("/logout")
              .logoutSuccessUrl("/login?logout")
              .permitAll()
          );
        return http.build();
    }
}
