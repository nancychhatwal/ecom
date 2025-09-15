package com.ecommerce.sb_ecom.config;

import com.ecommerce.sb_ecom.security.jwt.AuthEntryPointJwt;
import com.ecommerce.sb_ecom.security.jwt.AuthTokenFilter;
import com.ecommerce.sb_ecom.security.services.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private AuthEntryPointJwt unauthorizedExceptionHandler;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    /*We define AuthTokenFilter as a @Bean instead of just @Autowired because Spring
    Security’s filter chain expects to explicitly register the filter instance you want to use.*/
    @Bean
    public AuthTokenFilter authTokenFilter(){
        return new AuthTokenFilter();
    }
    //Retrieving authentication manager via AuthenticationConfiguration. There are other implementations of AuthenticationManager as well.
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception{
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authProvider(){
        DaoAuthenticationProvider daoProvider = new DaoAuthenticationProvider();
        daoProvider.setUserDetailsService(userDetailsService);
        daoProvider.setPasswordEncoder(passwordEncoder());
        return daoProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        //Disable CSRF (for stateless APIs).
        http.csrf(csrf->csrf.disable());
        http.httpBasic(Customizer.withDefaults());
        // Handle unauthorized requests with your custom AuthEntryPointJwt.
        http.exceptionHandling(ex->ex.authenticationEntryPoint(unauthorizedExceptionHandler));
        //Set session to stateless (no HTTP session storage).
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        //Tell Spring which endpoints are public (login, signup, docs, dev-only admin).
        http.authorizeHttpRequests(request->request
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/h2-console/**").permitAll()
                .requestMatchers("/signin/**").permitAll()
                .requestMatchers("/signup/**").permitAll()
                .requestMatchers("/api/admin/**").permitAll()
                .requestMatchers("/api/seller/**").hasAnyRole("ADMIN","SELLER")
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/images/**").permitAll()
                .anyRequest().authenticated());
        //Tell spring who's your authentication provider
        http.authenticationProvider(authProvider());
       // Apply your JWT filter before username/password auth.
        http.addFilterBefore(authTokenFilter(), UsernamePasswordAuthenticationFilter.class);
        //enable frame options
        http.headers(header->header.frameOptions(frameOption->frameOption.sameOrigin()));

        return http.build();

    }
}
