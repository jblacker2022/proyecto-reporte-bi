package com.proempresa.reportebi.entity.sql;

import java.util.List;

import com.proempresa.reportebi.entity.sql.BiCalificacion;
import com.proempresa.reportebi.entity.sql.BiCalificacionRcc;
import com.proempresa.reportebi.entity.sql.BiCantidadEmpresas;
import com.proempresa.reportebi.entity.sql.BiDatosHistoricos;
import com.proempresa.reportebi.entity.sql.BiDeudaTotal;
import com.proempresa.reportebi.entity.sql.BiTipoCuentaUltimoPeriodo;

public class BiDatosGenerales {

	public List<BiDatosCliente> datoCliente;
	public List<BiDatosHistoricos> datoHistorico;
	public List<BiDeudaTotal> datoDeudaTotal;
	public List<BiCalificacionRcc> datoCalificionRcc;
	public List<BiCantidadEmpresas> datoCantidadEmpresa;
	public List<BiCalificacion> datoCalificacion;
	public List<BiTipoCuentaUltimoPeriodo> datoTipoCuentaUltimoPeriodo;

	public BiDatosGenerales(List<BiDatosCliente> datoCliente, List<BiDatosHistoricos> datoHistorico,
			List<BiDeudaTotal> datoDeudaTotal, List<BiCalificacionRcc> datoCalificionRcc,
			List<BiCantidadEmpresas> datoCantidadEmpresa, List<BiCalificacion> datoCalificacion,
			List<BiTipoCuentaUltimoPeriodo> datoTipoCuentaUltimoPeriodo) {
		super();
		this.datoCliente = datoCliente;
		this.datoHistorico = datoHistorico;
		this.datoDeudaTotal = datoDeudaTotal;
		this.datoCalificionRcc = datoCalificionRcc;
		this.datoCantidadEmpresa = datoCantidadEmpresa;
		this.datoCalificacion = datoCalificacion;
		this.datoTipoCuentaUltimoPeriodo = datoTipoCuentaUltimoPeriodo;
	}

	public List<BiDatosCliente> getDatoCliente() {
		return datoCliente;
	}

	public List<BiDatosHistoricos> getDatoHistorico() {
		return datoHistorico;
	}

	public List<BiDeudaTotal> getDatoDeudaTotal() {
		return datoDeudaTotal;
	}

	public List<BiCalificacionRcc> getDatoCalificionRcc() {
		return datoCalificionRcc;
	}

	public List<BiCantidadEmpresas> getDatoCantidadEmpresa() {
		return datoCantidadEmpresa;
	}

	public List<BiCalificacion> getDatoCalificacion() {
		return datoCalificacion;
	}

	public List<BiTipoCuentaUltimoPeriodo> getDatoTipoCuentaUltimoPeriodo() {
		return datoTipoCuentaUltimoPeriodo;
	}

	public void setDatoCliente(List<BiDatosCliente> datoCliente) {
		this.datoCliente = datoCliente;
	}

	public void setDatoHistorico(List<BiDatosHistoricos> datoHistorico) {
		this.datoHistorico = datoHistorico;
	}

	public void setDatoDeudaTotal(List<BiDeudaTotal> datoDeudaTotal) {
		this.datoDeudaTotal = datoDeudaTotal;
	}

	public void setDatoCalificionRcc(List<BiCalificacionRcc> datoCalificionRcc) {
		this.datoCalificionRcc = datoCalificionRcc;
	}

	public void setDatoCantidadEmpresa(List<BiCantidadEmpresas> datoCantidadEmpresa) {
		this.datoCantidadEmpresa = datoCantidadEmpresa;
	}

	public void setDatoCalificacion(List<BiCalificacion> datoCalificacion) {
		this.datoCalificacion = datoCalificacion;
	}

	public void setDatoTipoCuentaUltimoPeriodo(List<BiTipoCuentaUltimoPeriodo> datoTipoCuentaUltimoPeriodo) {
		this.datoTipoCuentaUltimoPeriodo = datoTipoCuentaUltimoPeriodo;
	}

}
