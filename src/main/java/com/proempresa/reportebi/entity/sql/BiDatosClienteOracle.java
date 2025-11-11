package com.proempresa.reportebi.entity.sql;

public class BiDatosClienteOracle {
	private String dni;
	private String nombre;
	public BiDatosClienteOracle(String dni, String nombre) {
		super();
		this.dni = dni;
		this.nombre = nombre;
	}
	public BiDatosClienteOracle() {
		super();
	}
	public String getDni() {
		return dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
	
	

}
