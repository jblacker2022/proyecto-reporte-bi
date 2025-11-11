package com.proempresa.reportebi.security;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.ldap.userdetails.LdapUserDetails;

public class LdapUser implements UserDetails {

	private String nombrePersonal;
	private String email;
	private String codPersonal;
	private String grupoLdap;
	private UserDetails ldapUserDetails;

	public LdapUser(LdapUserDetails ldapUserDetails) {
		this.ldapUserDetails = ldapUserDetails;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		if(getGrupoLdap().equals("ADMIN")) {
			return AuthorityUtils.createAuthorityList("ADMIN");
		}else {
			return AuthorityUtils.createAuthorityList("USER");
		}
	}

	@Override
	public String getPassword() {
		return ldapUserDetails.getPassword();
	}

	@Override
	public String getUsername() {
		return ldapUserDetails.getUsername();
	}

	@Override
	public boolean isAccountNonExpired() {
		return ldapUserDetails.isCredentialsNonExpired();
	}

	@Override
	public boolean isAccountNonLocked() {
		return ldapUserDetails.isAccountNonLocked();
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return ldapUserDetails.isAccountNonExpired();
	}

	@Override
	public boolean isEnabled() {
		return ldapUserDetails.isEnabled();
	}

	public String getNombrePersonal() {
		return nombrePersonal;
	}

	public void setNombrePersonal(String nombrePersonal) {
		this.nombrePersonal = nombrePersonal;
	}

	public UserDetails getLdapUserDetails() {
		return ldapUserDetails;
	}

	public void setLdapUserDetails(UserDetails ldapUserDetails) {
		this.ldapUserDetails = ldapUserDetails;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCodPersonal() {
		return codPersonal;
	}

	public void setCodPersonal(String codPersonal) {
		this.codPersonal = codPersonal;
	}

	

	public String getGrupoLdap() {
		return grupoLdap;
	}

	public void setGrupoLdap(String grupoLdap) {
		this.grupoLdap = grupoLdap;
	}



	/**
	 * 
	 */
	private static final long serialVersionUID = -4952670325974552726L;

}
