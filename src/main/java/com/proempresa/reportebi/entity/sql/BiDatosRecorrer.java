package com.proempresa.reportebi.entity.sql;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "BI_DATA")
public class BiDatosRecorrer {

	@Column(name = "ID_DATA")
	@Id
	private Long idData;
	@Column(name = "DNI")
	private String dni;
	@Column(name = "IND_ESTADO")
	private String indEstado;
	
	@Column(name ="CONTENIDO")
	private String contenido;
	
	public BiDatosRecorrer() {
		super();
	}
	public BiDatosRecorrer(Long idData, String dni, String indEstado) {
		super();
		this.idData = idData;
		this.dni = dni;
		this.indEstado = indEstado;
	}
	public Long getIdData() {
		return idData;
	}
	public String getDni() {
		return dni;
	}
	public String getIndEstado() {
		return indEstado;
	}
	public void setIdData(Long idData) {
		this.idData = idData;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public void setIndEstado(String indEstado) {
		this.indEstado = indEstado;
	}
	public String getContenido() {
		return contenido;
	}
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	
	
	

}
