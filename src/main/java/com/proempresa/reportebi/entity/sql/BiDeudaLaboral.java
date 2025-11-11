package com.proempresa.reportebi.entity.sql;

public class BiDeudaLaboral {

	private String deudaLaboral;
	private String deudaTributaria;
	private String creditoHipotecario;
	private String creditoVehicular;
	

	public BiDeudaLaboral() {
		super();
	}

	public BiDeudaLaboral(String deudaLaboral, String deudaTributaria, String creditoHipotecario,
			String creditoVehicular) {
		super();
		this.deudaLaboral = deudaLaboral;
		this.deudaTributaria = deudaTributaria;
		this.creditoHipotecario = creditoHipotecario;
		this.creditoVehicular = creditoVehicular;
	}
	
	public String getDeudaLaboral() {
		return deudaLaboral;
	}
	public String getDeudaTributaria() {
		return deudaTributaria;
	}
	public String getCreditoHipotecario() {
		return creditoHipotecario;
	}
	public String getCreditoVehicular() {
		return creditoVehicular;
	}
	public void setDeudaLaboral(String deudaLaboral) {
		this.deudaLaboral = deudaLaboral;
	}
	public void setDeudaTributaria(String deudaTributaria) {
		this.deudaTributaria = deudaTributaria;
	}
	public void setCreditoHipotecario(String creditoHipotecario) {
		this.creditoHipotecario = creditoHipotecario;
	}
	public void setCreditoVehicular(String creditoVehicular) {
		this.creditoVehicular = creditoVehicular;
	}
	
	
	
	
}
