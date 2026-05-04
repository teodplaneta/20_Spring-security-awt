package es.teod.apirest.securitybase.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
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
public class SecutiryConfig {
	//añadido al meter jwtoken
	@Autowired
	private  JwtAuthenticationFilter jwtAuthenticationFilter;
	
	
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
		.csrf(csrf -> csrf.disable());
		http.authorizeHttpRequests(authorize -> authorize
			.requestMatchers("/registro","/", "/pwd/**","/login", "/logout","/verToken")
			.permitAll()
	 		.requestMatchers("/apirest/usuarios/**").hasAnyAuthority("ADMIN")
			.anyRequest().authenticated()
				);
		
		http.sessionManagement((session) -> session
	            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
		        );
		http.httpBasic(Customizer.withDefaults());
		//añadido al meter jwtoken
		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		
		
		return http.build();
	}
	
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	//añadido al meter jwtoken
	@Bean
   AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
	/**
	 * @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowedMethods(Arrays.asList("GET","POST", "OPTIONS"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
	 */
	
	// @Bean
    // CorsConfigurationSource configurationSource() {
    // CorsConfiguration config = new CorsConfiguration();
    // config.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
    // config.setAllowedMethods(Arrays.asList("POST", "GET", "PUT", "DELETE"));
    // config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
    // config.setAllowCredentials(true);

    // UrlBasedCorsConfigurationSource source = new
    // UrlBasedCorsConfigurationSource();
    // source.registerCorsConfiguration("/**", config);
    // return source;
    // }

    // @Bean
    // FilterRegistrationBean<CorsFilter> corsFilter() {
    // FilterRegistrationBean<CorsFilter> corsBean = new FilterRegistrationBean<>(
    // new CorsFilter(this.configurationSource()));
    // corsBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
    // return corsBean;
    // }

}
