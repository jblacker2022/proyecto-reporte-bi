package com.proempresa.reportebi.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;

import com.proempresa.reportebi.security.CustomUserDetailsContextMapper;



@EnableGlobalMethodSecurity(securedEnabled =true)
@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	
	@Value("${app.userSearchFilter}")
	private String userSearchFilter;
	
	@Value("${app.userSearchBase}")
	private String userSearchBase;
	
	@Value("${app.groupSearchBase}")
	private String groupSearchBase;
	
	@Value("${app.groupSearchFilter}")
	private String groupSearchFilter;
	
	@Value("${app.url}")
	private String url;
	
	@Value("${app.port}")
	private Integer port;
	
	@Value("${app.managerDn}")
	private String managerDn;
	
	@Value("${app.managerPassword}")
	private String managerPassword;

	@Override
	public void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.ldapAuthentication().userSearchFilter(userSearchFilter)
				.userSearchBase(userSearchBase)
				.groupSearchBase( groupSearchBase)
				.groupSearchFilter(groupSearchFilter)
				.userDetailsContextMapper(userDetailsContextMapper())
				.contextSource()
				.url(url)
				.port(port).managerDn(managerDn)
				.managerPassword(managerPassword);
	}
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		  http.authorizeRequests().
		  	 anyRequest().authenticated()
		  	 .and()
		  	 .csrf().disable()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
		
	}
	
	@Bean("authenticationManager")
	@Override
	protected AuthenticationManager authenticationManager() throws Exception {
		return super.authenticationManager();
	}

	@Bean
	public UserDetailsContextMapper userDetailsContextMapper() {
		return new CustomUserDetailsContextMapper();
	}
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	

}