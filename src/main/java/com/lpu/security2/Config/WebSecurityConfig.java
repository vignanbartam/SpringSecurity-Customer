package com.lpu.security2.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) {
		http.csrf((c)->c.disable());
		http.authorizeHttpRequests((req)->
		req.requestMatchers("/register","/public","/error").permitAll()
		.requestMatchers("/delete","/findAll").hasRole("ADMIN")
		.requestMatchers("/update").hasAnyRole("ADMIN","USER")
		.anyRequest().authenticated()); 
		
		http.formLogin(Customizer.withDefaults());   //for giving the  inbuild form activates
		http.httpBasic(Customizer.withDefaults());   //to work in the postman  path->(authorization->basic-auth->user.password)
		
		return http.build();
	}
	
	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}

}
