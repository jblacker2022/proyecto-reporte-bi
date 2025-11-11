package com.proempresa.reportebi.entity.sql;


public class BiDatosHistoricos {

	private String tipoEmpresa;
	private String agencia;
	private String region;
	private String rangoDesembolso;
	private String estadoCivil;
	private String edad;
	private String impDesembolso;
	private String numDiasPromAtrasado;
	private String numDiasMoroso;
	private String numTotCuotas;
	private String fecDesembolso;
	private String fecUltimoPago;
	
	
	public BiDatosHistoricos(String tipoEmpresa, String agencia, String region, String rangoDesembolso,
			String estadoCivil, String edad, String impDesembolso, String numDiasPromAtrasado, String numDiasMoroso,
			String numTotCuotas, String fecDesembolso, String fecUltimoPago) {
		super();
		this.tipoEmpresa = tipoEmpresa;
		this.agencia = agencia;
		this.region = region;
		this.rangoDesembolso = rangoDesembolso;
		this.estadoCivil = estadoCivil;
		this.edad = edad;
		this.impDesembolso = impDesembolso;
		this.numDiasPromAtrasado = numDiasPromAtrasado;
		this.numDiasMoroso = numDiasMoroso;
		this.numTotCuotas = numTotCuotas;
		this.fecDesembolso = fecDesembolso;
		this.fecUltimoPago = fecUltimoPago;
	}

	
	
	public String getTipoEmpresa() {
		return tipoEmpresa;
	}
	public String getAgencia() {
		return agencia;
	}
	public String getRegion() {
		return region;
	}
	public String getRangoDesembolso() {
		return rangoDesembolso;
	}
	public String getEstadoCivil() {
		return estadoCivil;
	}
	public String getEdad() {
		return edad;
	}
	public String getImpDesembolso() {
		return impDesembolso;
	}
	public String getNumDiasPromAtrasado() {
		return numDiasPromAtrasado;
	}
	public String getNumDiasMoroso() {
		return numDiasMoroso;
	}
	public String getNumTotCuotas() {
		return numTotCuotas;
	}
	public String getFecDesembolso() {
		return fecDesembolso;
	}
	public String getFecUltimoPago() {
		return fecUltimoPago;
	}
	public void setTipoEmpresa(String tipoEmpresa) {
		this.tipoEmpresa = tipoEmpresa;
	}
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public void setRangoDesembolso(String rangoDesembolso) {
		this.rangoDesembolso = rangoDesembolso;
	}
	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}
	public void setEdad(String edad) {
		this.edad = edad;
	}
	public void setImpDesembolso(String impDesembolso) {
		this.impDesembolso = impDesembolso;
	}
	public void setNumDiasPromAtrasado(String numDiasPromAtrasado) {
		this.numDiasPromAtrasado = numDiasPromAtrasado;
	}
	public void setNumDiasMoroso(String numDiasMoroso) {
		this.numDiasMoroso = numDiasMoroso;
	}
	public void setNumTotCuotas(String numTotCuotas) {
		this.numTotCuotas = numTotCuotas;
	}
	public void setFecDesembolso(String fecDesembolso) {
		this.fecDesembolso = fecDesembolso;
	}
	public void setFecUltimoPago(String fecUltimoPago) {
		this.fecUltimoPago = fecUltimoPago;
	}

	
	
	

}
