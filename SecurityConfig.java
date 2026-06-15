package employee.management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig{
	
	@Autowired
    private JwtAuthenticationFilter jwtFilter;
	
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

        .authorizeHttpRequests(auth -> auth

            .requestMatchers(
                "/auth/login",
                "/user/register",
                "/departments/**"
            ).permitAll()
                        
            
            .requestMatchers(HttpMethod.GET, "/employees/**")
            .hasAnyRole("ADMIN", "MANAGER")

            .requestMatchers("/employees/**")
            .hasRole("ADMIN")

            .requestMatchers(HttpMethod.GET, "/projects/**")
            .hasAnyRole("ADMIN", "MANAGER")

            .requestMatchers("/projects/**")
            .hasRole("ADMIN")

            .requestMatchers("/api/employee-projects/assign")
            .hasAnyRole("ADMIN", "MANAGER")

            .requestMatchers("/api/employee-projects/view/**")
            .hasAnyRole("ADMIN", "MANAGER", "EMPLOYEE")

            .anyRequest()
            .authenticated()
        )

        .addFilterBefore(
        		jwtFilter,
            UsernamePasswordAuthenticationFilter.class
        );

    return http.build();
    }

	@Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
