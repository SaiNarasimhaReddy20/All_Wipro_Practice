package com.gl.wipro.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.gl.wipro.service.CustomerUserDetailService;
import com.gl.wipro.service.OwnerUserDetailService;

@Configuration
public class SecurityConfiguration {
	@Autowired
	CustomerUserDetailService customUserDetailService;
	@Autowired
	OwnerUserDetailService ownerUserDetailService;
	
	//encrypt the password
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	//authentication
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
	    DaoAuthenticationProvider userAuthProvider = new DaoAuthenticationProvider();
	    userAuthProvider.setUserDetailsService(customUserDetailService);
	    userAuthProvider.setPasswordEncoder(passwordEncoder());

	    DaoAuthenticationProvider ownerAuthProvider = new DaoAuthenticationProvider();
	    ownerAuthProvider.setUserDetailsService(ownerUserDetailService);
	    ownerAuthProvider.setPasswordEncoder(passwordEncoder());

	    return http.getSharedObject(AuthenticationManagerBuilder.class)
	               .authenticationProvider(userAuthProvider)
	               .authenticationProvider(ownerAuthProvider)
	                .build();
	}
           

	

	//authorization
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http.csrf(csrf -> csrf.disable()) // disable CSRF for Postman testing
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers(
	                    "/user/register",
	                    "/user/login",
	                    "/owner/register",
	                    "/owner/login"
	                ).permitAll() // allow login & register without authentication
	                .anyRequest().authenticated() // everything else needs auth
	            )
	            .formLogin(form -> form.disable()) // disable default login form
	            .httpBasic(basic -> basic.disable()) // disable basic auth
	            .logout(logout -> logout
	            	    .logoutUrl("/logout")
	            	    .deleteCookies("JSESSIONID")
	            	    .invalidateHttpSession(true)
	            	    .clearAuthentication(true)
	            	    .logoutSuccessHandler((request, response, authentication) -> {
	            	        response.setStatus(200);
	            	        response.setContentType("application/json");
	            	        response.getWriter().write("{\"message\":\"Logout successful\"}");
	            	    })
	            	);


	        return http.build();
	    }
	
}
