package com.proempresa.reportebi.entity;

import java.io.Serializable;
import java.util.Date;

public class Usuario implements Serializable {

	private Long codUsuario;
	
	private String desUsuario;
	
	private String codPersonal;
	
	private String desAgencia;

	private String indBaja;

	private Date fecRegistro;

	private Date fecActualizacion;

	private String usuRegistro;

	private String usuActualizacion;

	private String desRol;

	private Long codRol;

	private String grupo;

	public String getUsuActualizacion() {
		return usuActualizacion;
	}

	public void setUsuActualizacion(String usuActualizacion) {
		this.usuActualizacion = usuActualizacion;
	}

	public String getGrupo() {
		return grupo;
	}

	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}

	public Long getCodRol() {
		return codRol;
	}

	public void setCodRol(Long codRol) {
		this.codRol = codRol;
	}

	public String getDesRol() {
		return desRol;
	}

	public void setDesRol(String desRol) {
		this.desRol = desRol;
	}

	public Long getCodUsuario() {
		return codUsuario;
	}

	public void setCodUsuario(Long codUsuario) {
		this.codUsuario = codUsuario;
	}

	public String getDesUsuario() {
		return desUsuario;
	}

	public void setDesUsuario(String desUsuario) {
		this.desUsuario = desUsuario;
	}

	public String getIndBaja() {
		return indBaja;
	}

	public void setIndBaja(String indBaja) {
		this.indBaja = indBaja;
	}

	public String getCodPersonal() {
		return codPersonal;
	}

	public void setCodPersonal(String codPersonal) {
		this.codPersonal = codPersonal;
	}

	public String getDesAgencia() {
		return desAgencia;
	}

	public void setDesAgencia(String desAgencia) {
		this.desAgencia = desAgencia;
	}

	public Date getFecRegistro() {
		return fecRegistro;
	}

	public void setFecRegistro(Date fecRegistro) {
		this.fecRegistro = fecRegistro;
	}

	public Date getFecActualizacion() {
		return fecActualizacion;
	}

	public void setFecActualizacion(Date fecActualizacion) {
		this.fecActualizacion = fecActualizacion;
	}

	public String getUsuRegistro() {
		return usuRegistro;
	}

	public void setUsuRegistro(String usuRegistro) {
		this.usuRegistro = usuRegistro;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
