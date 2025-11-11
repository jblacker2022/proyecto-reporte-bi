package com.proempresa.reportebi.entity.sql;

public class BiTipoCuentaUltimoPeriodo {

	private String nomEmpresa;
	private String saldo;
	private String codCuota;
	private String tipoCredito;

	public BiTipoCuentaUltimoPeriodo(String nomEmpresa, String saldo, String codCuota, String tipoCredito) {
		super();
		this.nomEmpresa = nomEmpresa;
		this.saldo = saldo;
		this.codCuota = codCuota;
		this.tipoCredito = tipoCredito;
	}

	public String getNomEmpresa() {
		return nomEmpresa;
	}

	public String getSaldo() {
		return saldo;
	}

	public String getCodCuota() {
		return codCuota;
	}

	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setNomEmpresa(String nomEmpresa) {
		this.nomEmpresa = nomEmpresa;
	}

	public void setSaldo(String saldo) {
		this.saldo = saldo;
	}

	public void setCodCuota(String codCuota) {
		this.codCuota = codCuota;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

}
