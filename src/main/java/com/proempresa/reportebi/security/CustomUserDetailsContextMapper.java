package com.proempresa.reportebi.security;

import java.util.Collection;

import javax.naming.NamingException;
import javax.naming.directory.Attributes;

import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.ldap.userdetails.LdapUserDetails;
import org.springframework.security.ldap.userdetails.LdapUserDetailsMapper;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;

@Configuration
public class CustomUserDetailsContextMapper extends LdapUserDetailsMapper implements UserDetailsContextMapper {

	@Override
	public UserDetails mapUserFromContext(DirContextOperations ctx, String username,
			Collection<? extends GrantedAuthority> authorities) {

		Attributes attributes = ctx.getAttributes();
		UserDetails ldapUserDetails = (UserDetails) super.mapUserFromContext(ctx, username, authorities);

		LdapUser ldapUser = null;
		String nombrePersonal = null;
		String email = null;
		String codPersonal = null;
		String grupoLdap = null;
		try {
			nombrePersonal = attributes.get("displayName").get().toString();
			codPersonal = attributes.get("initials").get().toString();
			String[] groups = ctx.getStringAttributes("memberOf");
			for (String group : groups) {
				String name = group.toString().split(",")[0].split("=")[1];
				switch (name) {
				case "DL_WEB_COMITE_ADMIN":
					grupoLdap = "ADMIN";
					break;
				case "DL_ABOGADOS_INTERNOS":
					grupoLdap = "ABOGADO";
					break;	
				case "DL_GESTORDERECUPERACIONES":
					grupoLdap = "GESTOR_RECUPERACION";
					break;	
				default:
					break;
				}
				/*switch (name) {
				case "DL_WEB_COMITE_ADMIN":
					grupoLdap ="ADMIN";
				default:
					break;
				}*/

			}

			ldapUser = new LdapUser((LdapUserDetails) ldapUserDetails);
			ldapUser.setNombrePersonal(nombrePersonal);
			ldapUser.setEmail(email);
			ldapUser.setCodPersonal(codPersonal);
			ldapUser.setGrupoLdap(grupoLdap == null ? "USER" : grupoLdap);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return ldapUser;
	}

	@Override
	public void mapUserToContext(UserDetails user, DirContextAdapter ctx) {

	}

}
