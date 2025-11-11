package com.proempresa.reportebi.auth;

import java.util.HashMap;
import java.util.Map;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;

import com.proempresa.reportebi.security.LdapUser;


@Configuration
public class InfoAdicionalToken implements TokenEnhancer {

	@Override
	public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication) {
		LdapUser userPrincipal = (LdapUser) authentication.getPrincipal();
		Map<String, Object> info = new HashMap<String, Object>();
		info.put("cod_personal", userPrincipal.getCodPersonal());
		info.put("nom_personal", userPrincipal.getNombrePersonal());
		info.put("grupo", userPrincipal.getGrupoLdap());
		((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(info);
		return accessToken;
	}
}
