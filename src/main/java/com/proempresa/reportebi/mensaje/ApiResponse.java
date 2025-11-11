package com.proempresa.reportebi.mensaje;

public class ApiResponse {

	private Boolean success;
	private String mensaje;
	private Object objeto;
	
	
	
	
	public ApiResponse() {
		super();
	}

	public ApiResponse(Boolean success, String mensaje, Object objeto) {
		super();
		this.success = success;
		this.mensaje = mensaje;
		this.objeto = objeto;
	}

	public Boolean getSuccess() {
		return success;
	}

	public String getMensaje() {
		return mensaje;
	}

	public Object getObjeto() {
		return objeto;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public void setData(Object objeto) {
		this.objeto = objeto;
	}

}
