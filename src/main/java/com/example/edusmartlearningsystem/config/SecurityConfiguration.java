package com.example.edusmartlearningsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.edusmartlearningsystem.service.CustomUserDetailService;

@Configuration
public class SecurityConfiguration {

	
//	private final CustomUserDetailService customUserDetailService;
	
//	public SecurityConfiguration(@Lazy CustomUserDetailService customUserDetailService) {
//		this.customUserDetailService=customUserDetailService;
//	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
		 http
         .csrf(csrf -> csrf.disable())
         .authorizeHttpRequests(auth -> auth
             .requestMatchers("/public/**").permitAll()
             .anyRequest().authenticated()
        )
         .formLogin(form -> form.defaultSuccessUrl("/home", true));

		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		// TODO Auto-generated method stub
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager manager(AuthenticationConfiguration authConfig)throws Exception{
		return authConfig.getAuthenticationManager();
	}
	
	@Bean
	public CustomUserDetailService customUserDetailService() {
		return new CustomUserDetailService();
	}
//	@Autowired
//	public void configureGlobal(AuthenticationManagerBuilder auth)throws Exception{
////		auth.userDetailService(customUserDetailService).passwordEncoder(PasswordEncoder());
//		auth.userDetailsService(customUserDetailService).passwordEncoder(passwordEncoder());
//	}

	}
