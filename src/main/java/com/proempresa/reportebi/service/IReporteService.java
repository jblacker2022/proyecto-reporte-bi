package com.proempresa.reportebi.service;


import java.io.ByteArrayInputStream;

import com.proempresa.reportebi.entity.oracle.ListaGeneradoImprimir;


public interface IReporteService {
	
	public  ListaGeneradoImprimir ListaDataGeneradoDni(String dni);
	public byte[]/*ByteArrayInputStream*/ generarPorDni(ListaGeneradoImprimir data);
}

