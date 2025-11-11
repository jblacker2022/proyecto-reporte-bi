package com.proempresa.reportebi.entity.sql;

public class BiVisitaBastaYa {

	private String supervisor;
	private String fecha;
	private String tipoSupervisor;
	private String observacionCredito;
	private String comentarios;
	
	public BiVisitaBastaYa() {
		super();
	}

	public BiVisitaBastaYa(String supervisor, String fecha, String tipoSupervisor, String observacionCredito,
			String comentarios) {
		super();
		this.supervisor = supervisor;
		this.fecha = fecha;
		this.tipoSupervisor = tipoSupervisor;
		this.observacionCredito = observacionCredito;
		this.comentarios = comentarios;
	}
	
	public String getSupervisor() {
		return supervisor;
	}
	public String getFecha() {
		return fecha;
	}
	public String getTipoSupervisor() {
		return tipoSupervisor;
	}
	public String getObservacionCredito() {
		return observacionCredito;
	}
	public String getComentarios() {
		return comentarios;
	}
	public void setSupervisor(String supervisor) {
		this.supervisor = supervisor;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public void setTipoSupervisor(String tipoSupervisor) {
		this.tipoSupervisor = tipoSupervisor;
	}
	public void setObservacionCredito(String observacionCredito) {
		this.observacionCredito = observacionCredito;
	}
	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}
	
	
	
	
	
	
	
}
