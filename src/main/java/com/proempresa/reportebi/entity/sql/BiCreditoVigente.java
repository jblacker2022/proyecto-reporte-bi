package com.proempresa.reportebi.entity.sql;

public class BiCreditoVigente {
	
	private String tipoCredito;
	private String credito;
	private String situacion;
	private String desembolso;
	private String capital;
	private String saldoCompensatorio;
	private String saldoDevengado;
	private String cuotas;
	private String cuotaPendiente;
	private String cuotaPagada;
	private String numCreditos;
	private String numMoroso;
	
	
	public BiCreditoVigente() {
		super();
	}


	public BiCreditoVigente(String tipoCredito,String credito, String situacion, String desembolso, String capital,
			String saldoCompensatorio, String saldoDevengado/*, String cuotas, String cuotaPendiente, String cuotaPagada,
			String numCreditos, String numMoroso*/) {
		super();
		this.tipoCredito = tipoCredito;
		this.credito = credito;
		this.situacion = situacion;
		this.desembolso = desembolso;
		this.capital = capital;
		this.saldoCompensatorio = saldoCompensatorio;
		this.saldoDevengado = saldoDevengado;
		/*this.cuotas = cuotas;
		this.cuotaPendiente = cuotaPendiente;
		this.cuotaPagada = cuotaPagada;
		this.numCreditos = numCreditos;
		this.numMoroso = numMoroso;*/
	}


	public String getSituacion() {
		return situacion;
	}

	public String getDesembolso() {
		return desembolso;
	}

	public String getCapital() {
		return capital;
	}

	public String getSaldoCompensatorio() {
		return saldoCompensatorio;
	}

	public String getSaldoDevengado() {
		return saldoDevengado;
	}

	public String getCuotas() {
		return cuotas;
	}

	public String getCuotaPendiente() {
		return cuotaPendiente;
	}

	public String getCuotaPagada() {
		return cuotaPagada;
	}

	public String getNumCreditos() {
		return numCreditos;
	}

	public String getNumMoroso() {
		return numMoroso;
	}



	public void setSituacion(String situacion) {
		this.situacion = situacion;
	}

	public void setDesembolso(String desembolso) {
		this.desembolso = desembolso;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public void setSaldoCompensatorio(String saldoCompensatorio) {
		this.saldoCompensatorio = saldoCompensatorio;
	}

	public void setSaldoDevengado(String saldoDevengado) {
		this.saldoDevengado = saldoDevengado;
	}

	public void setCuotas(String cuotas) {
		this.cuotas = cuotas;
	}

	public void setCuotaPendiente(String cuotaPendiente) {
		this.cuotaPendiente = cuotaPendiente;
	}

	public void setCuotaPagada(String cuotaPagada) {
		this.cuotaPagada = cuotaPagada;
	}

	public void setNumCresitos(String numCreditos) {
		this.numCreditos = numCreditos;
	}

	public void setNumMoroso(String numMoroso) {
		this.numMoroso = numMoroso;
	}

	
	public void setNumCreditos(String numCreditos) {
		this.numCreditos = numCreditos;
	}

	public String getTipoCredito() {
		return tipoCredito;
	}

	public String getCredito() {
		return credito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	public void setCredito(String credito) {
		this.credito = credito;
	}
	
	
	
	
	
	

}
