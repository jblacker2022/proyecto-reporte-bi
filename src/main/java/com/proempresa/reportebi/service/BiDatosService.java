package com.proempresa.reportebi.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proempresa.reportebi.entity.oracle.BiDatosGenerales;
import com.proempresa.reportebi.entity.oracle.ListaGeneradoImprimir;
import com.proempresa.reportebi.entity.sql.BiCalificacionRcc;
import com.proempresa.reportebi.entity.sql.BiCantidadEmpresas;
import com.proempresa.reportebi.entity.sql.BiCreditoVigente;
import com.proempresa.reportebi.entity.sql.BiDatosCliente;
import com.proempresa.reportebi.entity.sql.BiDatosHistoricos;
import com.proempresa.reportebi.entity.sql.BiDatosRecorrer;
import com.proempresa.reportebi.entity.sql.BiDeudaLaboral;
import com.proempresa.reportebi.entity.sql.BiDeudaTotal;
import com.proempresa.reportebi.entity.sql.BiDireccion;
import com.proempresa.reportebi.entity.sql.BiTipoCuentaUltimoPeriodo;
import com.proempresa.reportebi.entity.sql.BiVisitaBastaYa;
import com.proempresa.reportebi.mensaje.ApiResponse;
import com.proempresa.reportebi.repository.oracle.BiDataRecorrerRepository;
import com.proempresa.reportebi.repository.oracle.DataOracle;
import com.proempresa.reportebi.repository.sql.DataSql;

@Service
public class BiDatosService {
	
	private static final Logger logger = LoggerFactory.getLogger(BiDatosService.class);
	
	@Autowired
	private DataOracle oracleRepositorio;

	@Autowired
	private DataSql sqlRepositorio;

	@Autowired
	private BiDataRecorrerRepository dataRecorrerRepositorio;

	public ListaGeneradoImprimir ListaDataGenerado() throws ParseException {
		ArrayList<BiDatosGenerales> lista = new ArrayList<BiDatosGenerales>();
		@SuppressWarnings("unused")
		ApiResponse response = null;
		ListaGeneradoImprimir generado = new ListaGeneradoImprimir();
		List<BiDatosRecorrer> dataRecorrida = dataRecorrerRepositorio.findByIndEstado("N");
		logger.info("tamaño de lista "+dataRecorrida.size()+"masivo");
		try {
			if (dataRecorrida.isEmpty() || dataRecorrida == null) {
				response = new ApiResponse(true, "No  no existe data para generar.", null);
			} else {
				dataRecorrida.stream().forEach(dataItem->{
				//dataRecorrida.stream().sorted().forEach(dataItem->{
					BiDatosGenerales datosGenerales = null;
					BiDatosRecorrer dataSave = null; 
					dataSave=	dataRecorrerRepositorio.findByDni(dataItem.getDni());
					if(dataSave==null) {
						logger.info("No no existe data para generar");
					}else {
						List<BiDatosCliente> getDatosCliente = sqlRepositorio.getDatosCliente(dataItem.getDni());
						List<BiDatosHistoricos> getHistorico = sqlRepositorio.getHistorico(dataItem.getDni());
						List<BiDeudaTotal> getDeudaTotalSoles=sqlRepositorio.getDeudaTotalSoles(dataItem.getDni());
						List<BiCalificacionRcc> getCalificacionRcc = sqlRepositorio.getCalificacionRcc(dataItem.getDni());
						List<BiDeudaLaboral> getDeudaLaboral = sqlRepositorio.getDeudaLaboral(dataItem.getDni());
						List<BiCantidadEmpresas> getCantidadEmpresa = sqlRepositorio.getCantidadEmpresa(dataItem.getDni());
						List<BiTipoCuentaUltimoPeriodo> getTiposCuentaUltimoPeriodo = sqlRepositorio.getTiposCuentaUltimoPeriodo(dataItem.getDni());
						List<BiDireccion> getDireccion = sqlRepositorio.getDireccion(dataItem.getDni());
						List<BiVisitaBastaYa> getVisita = sqlRepositorio.getUltimaVisitaBastaYa(dataItem.getDni());
						List<BiCreditoVigente> getCreVigente = sqlRepositorio.getCreditoVigente(dataItem.getDni());
						datosGenerales = new BiDatosGenerales(getDatosCliente, getHistorico, getDeudaTotalSoles,
								getCalificacionRcc, getCantidadEmpresa, getDeudaLaboral, getTiposCuentaUltimoPeriodo,
								getDireccion,getVisita,getCreVigente);
						lista.add(datosGenerales);
						dataRecorrerRepositorio.save(dataSave);
					}
				});
				generado = new ListaGeneradoImprimir(lista);
			}
		} catch (Exception ex) {
			logger.error("[BiDatosService-ListaGeneradoImprimir ] - "+ex.getMessage());
		}
		return generado;
	}

	public ListaGeneradoImprimir ListaDataGeneradoDni(String dni) throws ParseException {
		List<BiDatosGenerales> lista = new ArrayList<BiDatosGenerales>();
		BiDatosGenerales datosGenerales = null;
		ListaGeneradoImprimir generado = new ListaGeneradoImprimir();
		logger.info("Dni ingresado " + dni);
		try {
		if (dni != null) {
			List<BiDatosCliente> getDatosCliente = oracleRepositorio.getDatosCliente(dni);
			List<BiDatosHistoricos> getHistorico = sqlRepositorio.getHistorico(dni);
			List<BiDeudaTotal> getDeudaTotalSoles = sqlRepositorio.getDeudaTotalSoles(dni);
			List<BiCalificacionRcc> getCalificacionRcc = sqlRepositorio.getCalificacionRcc(dni);
			List<BiDeudaLaboral> getDeudaLaboral = sqlRepositorio.getDeudaLaboral(dni);
			List<BiCantidadEmpresas> getCantidadEmpresa = sqlRepositorio.getCantidadEmpresa(dni);
			List<BiTipoCuentaUltimoPeriodo> getTiposCuentaUltimoPeriodo = sqlRepositorio.getTiposCuentaUltimoPeriodo(dni);
			List<BiDireccion> getDireccion = sqlRepositorio.getDireccion(dni);
			List<BiVisitaBastaYa> getVisita = sqlRepositorio.getUltimaVisitaBastaYa(dni);
			List<BiCreditoVigente> getCreVigente = sqlRepositorio.getCreditoVigente(dni);
			datosGenerales = new BiDatosGenerales(getDatosCliente, getHistorico, getDeudaTotalSoles, getCalificacionRcc,
					getCantidadEmpresa, getDeudaLaboral, getTiposCuentaUltimoPeriodo, getDireccion,getVisita,getCreVigente);
			lista.add(datosGenerales);
			generado = new ListaGeneradoImprimir(lista);
			if(getDatosCliente == null) {
				return new ListaGeneradoImprimir();
			}
		} else {
			return new ListaGeneradoImprimir();
		}
		} catch (Exception e) {
			logger.error("[BiDatosService-ListaGeneradoImprimir ] - "+e.getMessage());
			return  new ListaGeneradoImprimir();
		}
		return generado;
	}

	public ApiResponse ListadoDataParaImpresion() throws ParseException {
		List<BiDatosGenerales> lista = new ArrayList<BiDatosGenerales>();
		ApiResponse response = null;
		BiDatosGenerales datosGenerales = null;
		ListaGeneradoImprimir generado = new ListaGeneradoImprimir();
		List<BiDatosRecorrer> dataRecorrida = dataRecorrerRepositorio.findByIndEstado("P");
		logger.info("tamaño de lista "+dataRecorrida.size()+" masivo");
		try {
			if (dataRecorrida.isEmpty() || dataRecorrida == null) {
				response = new ApiResponse(true, "No  no existe data para generar.", null);
			} else {
				for (int i = 0; i < dataRecorrida.size(); i++) {
					BiDatosRecorrer dataSave = dataRecorrerRepositorio.findByDni(dataRecorrida.get(i).getDni());
					if (dataSave == null) {
						response = new ApiResponse(true, "No no existe data para generar.", null);
					} else {
						List<BiDatosCliente> getDatosCliente = sqlRepositorio.getDatosCliente(dataRecorrida.get(i).getDni());
						List<BiDatosHistoricos> getHistorico = sqlRepositorio.getHistorico(dataRecorrida.get(i).getDni());
						List<BiDeudaTotal> getDeudaTotalSoles = sqlRepositorio.getDeudaTotalSoles(dataRecorrida.get(i).getDni());
						List<BiCalificacionRcc> getCalificacionRcc = sqlRepositorio.getCalificacionRcc(dataRecorrida.get(i).getDni());
						List<BiDeudaLaboral> getDeudaLaboral = sqlRepositorio.getDeudaLaboral(dataRecorrida.get(i).getDni());
						List<BiCantidadEmpresas> getCantidadEmpresa = sqlRepositorio.getCantidadEmpresa(dataRecorrida.get(i).getDni());
						List<BiTipoCuentaUltimoPeriodo> getTiposCuentaUltimoPeriodo = sqlRepositorio.getTiposCuentaUltimoPeriodo(dataRecorrida.get(i).getDni());
						List<BiDireccion> getDireccion = sqlRepositorio.getDireccion(dataRecorrida.get(i).getDni());
						List<BiVisitaBastaYa> getVisita = sqlRepositorio.getUltimaVisitaBastaYa(dataRecorrida.get(i).getDni());
						List<BiCreditoVigente> getCreVigente = sqlRepositorio.getCreditoVigente(dataRecorrida.get(i).getDni());
						datosGenerales = new BiDatosGenerales(getDatosCliente, getHistorico, getDeudaTotalSoles,
								getCalificacionRcc, getCantidadEmpresa, getDeudaLaboral, getTiposCuentaUltimoPeriodo,
								getDireccion,getVisita,getCreVigente);
						lista.add(datosGenerales);
						generado = new ListaGeneradoImprimir(lista);
						dataRecorrerRepositorio.save(dataSave);
						response = new ApiResponse(true, "Se genero la data del dni " + dataRecorrida.get(i).getDni() + "",generado);
					}
				}
			}
		} catch (Exception e) {
			logger.error("[BiDatosService-ListadoDataParaImpresion ] - "+e.getMessage());
			return  new ApiResponse();
		}
		return response;
	}

}
