package com.leangsim.phoneshope.config.security;


import com.leangsim.phoneshope.config.jwt.TokenVerifyFilter;
import com.leangsim.phoneshope.util.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final PasswordEncoder passwordEncoder;

    public SecurityConfig(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .authorities(RoleEnum.ADMIN.getAuthorities())
                .build();

        UserDetails sale = User.builder()
                .username("sale")
                .password(passwordEncoder.encode("sale123"))
                .authorities(RoleEnum.SALE.getAuthorities())
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user123"))
                .authorities(RoleEnum.USER.getAuthorities())
                .build();

        return new InMemoryUserDetailsManager(admin, sale, user);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   UserDetailsService userDetailsService,
                                                   JwtUtil jwtUtil) throws Exception {

        TokenVerifyFilter tokenVerifyFilter = new TokenVerifyFilter(userDetailsService, jwtUtil);

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/", "/index.html", "/css/**", "/js/**").permitAll()
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/swagger-resources/**",
                                "/webjars/**"
                        ).permitAll()

                        .requestMatchers(HttpMethod.POST, "/brands/**").hasAuthority("brand:write")
                        .requestMatchers(HttpMethod.PUT, "/brands/**").hasAuthority("brand:write")
                        .requestMatchers(HttpMethod.GET, "/brands/**").hasAuthority("brand:read")

                        .requestMatchers(HttpMethod.POST, "/models/**").hasAuthority("model:write")
                        .requestMatchers(HttpMethod.PUT, "/models/**").hasAuthority("model:write")
                        .requestMatchers(HttpMethod.GET, "/models/**").hasAuthority("model:read")

                        .requestMatchers(HttpMethod.POST, "/products/**").hasAuthority("product:write")
                        .requestMatchers(HttpMethod.PUT, "/products/**").hasAuthority("product:write")
                        .requestMatchers(HttpMethod.GET, "/products/**").hasAuthority("product:read")

                        .requestMatchers(HttpMethod.POST, "/sales/**").hasAuthority("sale:write")
                        .requestMatchers(HttpMethod.DELETE, "/sales/**").hasAuthority("sale:write")
                        .requestMatchers(HttpMethod.GET, "/sales/**").hasAuthority("sale:read")

                        .requestMatchers(HttpMethod.GET, "/reports/**").hasAuthority("report:read")

                        .anyRequest().authenticated()
                )
                .addFilterAfter(tokenVerifyFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}