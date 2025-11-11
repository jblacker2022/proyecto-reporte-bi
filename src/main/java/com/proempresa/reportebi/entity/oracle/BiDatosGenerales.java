package com.proempresa.reportebi.entity.oracle;

import java.util.List;

import com.proempresa.reportebi.entity.sql.BiCalificacion;
import com.proempresa.reportebi.entity.sql.BiCalificacionRcc;
import com.proempresa.reportebi.entity.sql.BiCantidadEmpresas;
import com.proempresa.reportebi.entity.sql.BiCreditoVigente;
import com.proempresa.reportebi.entity.sql.BiDatosCliente;
import com.proempresa.reportebi.entity.sql.BiDatosHistoricos;
import com.proempresa.reportebi.entity.sql.BiDeudaLaboral;
import com.proempresa.reportebi.entity.sql.BiDeudaTotal;
import com.proempresa.reportebi.entity.sql.BiDireccion;
import com.proempresa.reportebi.entity.sql.BiTipoCuentaUltimoPeriodo;
import com.proempresa.reportebi.entity.sql.BiVisitaBastaYa;

public class BiDatosGenerales {

	public List<BiDatosCliente> datoCliente;
	public List<BiDatosHistoricos> datoHistorico;
	public List<BiDeudaTotal> datoDeudaTotal;
	public List<BiCalificacionRcc> datoCalificionRcc;
	public List<BiCantidadEmpresas> datoCantidadEmpresa;
	public List<BiCalificacion> datoCalificacion;
	public List<BiDeudaLaboral> datoDeudaLaboral;
	public List<BiTipoCuentaUltimoPeriodo> datoTipoCuentaUltimoPeriodo;
	public List<BiDireccion> datoDireccion;
	public List<BiVisitaBastaYa> ultimaVisitaBastaYa;
	public List<BiCreditoVigente> creditoVigente;

	public BiDatosGenerales(List<BiDatosCliente> datoCliente, List<BiDatosHistoricos> datoHistorico,
			List<BiDeudaTotal> datoDeudaTotal, List<BiCalificacionRcc> datoCalificionRcc,
			List<BiCantidadEmpresas> datoCantidadEmpresa,
			// List<BiCalificacion> datoCalificacion,
			List<BiDeudaLaboral> datoDeudaLaboral, List<BiTipoCuentaUltimoPeriodo> datoTipoCuentaUltimoPeriodo,
			List<BiDireccion> datoDireccion, List<BiVisitaBastaYa> ultimaVisitaBastaYa,
			List<BiCreditoVigente> creditoVigente) {
		super();
		this.datoCliente = datoCliente;
		this.datoHistorico = datoHistorico;
		this.datoDeudaTotal = datoDeudaTotal;
		this.datoCalificionRcc = datoCalificionRcc;
		this.datoCantidadEmpresa = datoCantidadEmpresa;
		// this.datoCalificacion = datoCalificacion;
		this.datoDeudaLaboral = datoDeudaLaboral;
		this.datoTipoCuentaUltimoPeriodo = datoTipoCuentaUltimoPeriodo;
		this.datoDireccion = datoDireccion;
		this.ultimaVisitaBastaYa = ultimaVisitaBastaYa;
		this.creditoVigente = creditoVigente;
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

	public List<BiDeudaLaboral> getDatoDeudaLaboral() {
		return datoDeudaLaboral;
	}

	public List<BiDireccion> getDatoDireccion() {
		return datoDireccion;
	}

	public void setDatoDeudaLaboral(List<BiDeudaLaboral> datoDeudaLaboral) {
		this.datoDeudaLaboral = datoDeudaLaboral;
	}

	public void setDatoDireccion(List<BiDireccion> datoDireccion) {
		this.datoDireccion = datoDireccion;
	}

	public List<BiVisitaBastaYa> getUltimaVisitaBastaYa() {
		return ultimaVisitaBastaYa;
	}

	public void setUltimaVisitaBastaYa(List<BiVisitaBastaYa> ultimaVisitaBastaYa) {
		this.ultimaVisitaBastaYa = ultimaVisitaBastaYa;
	}

	public List<BiCreditoVigente> getCreditoVigente() {
		return creditoVigente;
	}

	public void setCreditoVigente(List<BiCreditoVigente> creditoVigente) {
		this.creditoVigente = creditoVigente;
	}

}
