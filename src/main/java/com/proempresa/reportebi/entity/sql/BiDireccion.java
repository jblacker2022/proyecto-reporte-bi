package com.proempresa.reportebi.entity.sql;

public class BiDireccion {
	
	
	private String tipo;
	private String direccion;
	
	public BiDireccion(String tipo, String direccion) {
		super();
		this.tipo = tipo;
		this.direccion = direccion;
	}
	public String getTipo() {
		return tipo;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	
	
}
