package com.proempresa.reportebi.entity.sql;

public class BiDatosCliente {

	private String relacion;
	private String nombre;
	private String dni;
	private String calificacion;
	
	public BiDatosCliente(String nombre,String dni) {
		this.nombre = nombre;
		this.dni = dni;
	}

	public BiDatosCliente(String nombre, String dni, String relacion, String calificacion) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.relacion = relacion;
		this.calificacion = calificacion;
	}

	public String getRelacion() {
		return relacion;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDni() {
		return dni;
	}

	public String getCalificacion() {
		return calificacion;
	}

	public void setRelacion(String relacion) {
		this.relacion = relacion;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public void setCalificacion(String calificacion) {
		this.calificacion = calificacion;
	}

}
