package com.proempresa.reportebi.entity.oracle;

import java.util.List;

public class ListaGeneradoImprimir {
	
	List<BiDatosGenerales> listaDataImprimir;

	public List<BiDatosGenerales> getListaDataImprimir() {
		return listaDataImprimir;
	}

	public void setListaDataImprimir(List<BiDatosGenerales> listaDataImprimir) {
		this.listaDataImprimir = listaDataImprimir;
	}

	public ListaGeneradoImprimir(List<BiDatosGenerales> listaDataImprimir) {
		super();
		this.listaDataImprimir = listaDataImprimir;
	}

	public ListaGeneradoImprimir() {
		super();
	}
		
}
