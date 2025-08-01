package com.systemax.selenium.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	@Lazy
	private UserDetailsService userDetailsService;

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// public PasswordEncoder passwordEncoder() {
	// return new NoOpPasswordEncoder();
	// }

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests((requests) -> requests.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults())
				// . formLogin(formLogin ->
				// formLogin.loginPage("/automationExecutorLogin").permitAll())
//				.formLogin(formLogin ->
//				formLogin.loginPage("/login")
//				.defaultSuccessUrl("/automationExectionHomePage", true)
				//.permitAll())
				.logout(logout ->
				logout
				.logoutUrl("/logout")
				//.logoutSuccessUrl("/login?logout")
				.logoutSuccessUrl("/login?logout")
				.deleteCookies("JSESSIONID")
				.invalidateHttpSession(true)
				.permitAll()
				)
				.sessionManagement(sessionManagement -> sessionManagement.invalidSessionUrl("/login?session=invalid")
						.sessionFixation().none().maximumSessions(1).maxSessionsPreventsLogin(true)
						.sessionRegistry(sessionRegistry()))
				.sessionManagement(
						sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED));

		// .sessionManagement(session -> session
		
		// .maximumSessions(2)
		// .maxSessionsPreventsLogin(true))

		// .logout((logout) -> logout
		// .logoutSuccessUrl("automationExectionHomePage")
		// .permitAll());
		// .logout((logout) -> logout
		// .deleteCookies("JSESSIONID")
		// );

		return http.build();
	}

	//
	// @Autowired
	// public void configureGlobal(AuthenticationManagerBuilder auth) throws
	// Exception {
	// auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
	// }

	@Bean
	public SessionRegistry sessionRegistry() {
		return new SessionRegistryImpl();
	}
	
	@Bean
	public HttpSessionEventPublisher httpSessionEventPublisher() {
	return new HttpSessionEventPublisher();
	}
	
}
