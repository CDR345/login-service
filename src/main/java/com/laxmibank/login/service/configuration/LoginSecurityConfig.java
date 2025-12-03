package com.laxmibank.login.service.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class LoginSecurityConfig {


    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http)throws Exception{
        http.authorizeHttpRequests((requests)->
                requests.requestMatchers("/api/v1/**").authenticated()
                        .requestMatchers("/notice","/contact").permitAll());
        http.formLogin(withDefaults());
        http.httpBasic(withDefaults());
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource){
       // UserDetails user=User.withUsername("Vijaya").password("{noop}12345").authorities("read").build();
       // UserDetails admin =User.withUsername("admin")
         //       .password("{bcrypt}$2a$12$EigbNJHa4iarosgfdL/z1O7wCcgdbLts9Y12Xu83ncVRs7DMLLgw.").authorities("admin").build();
        //return new InMemoryUserDetailsManager(user,admin);
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
