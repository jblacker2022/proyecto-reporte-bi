package com.proempresa.reportebi.repository.sql;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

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

@Repository
public class DataSql {

	private static final Logger LOG = LoggerFactory.getLogger(DataSql.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	Locale usLocale = Locale.US;
	NumberFormat usNumberFormat = NumberFormat.getInstance(usLocale);

	SimpleDateFormat formatFecha = new SimpleDateFormat("dd/MM/yyyy");

	public List<BiDeudaTotal> getDeudaTotalSoles(String dni) {
		List<BiDeudaTotal> getDeuda = new ArrayList<BiDeudaTotal>();
		try {
			getDeuda = jdbcTemplate.query(
					"SELECT ANO,[01],[02],[03],[04],[05],[06],[07],[08],[09],[10],[11],[12],MAYOR_DEUDA,NOM_EMPRESA FROM Tb_Pivot_Deuda WHERE DOCCIV ='"
							+ dni + "' ORDER BY ANO DESC ",
					(rs, rowNum) -> new BiDeudaTotal(rs.getString(1) == null ? "-" : rs.getString(1),
							usNumberFormat.format(rs.getDouble(2)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(2)),
							usNumberFormat.format(rs.getDouble(3)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(3)),
							usNumberFormat.format(rs.getDouble(4)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(4)),
							usNumberFormat.format(rs.getDouble(5)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(5)),
							usNumberFormat.format(rs.getDouble(6)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(6)),
							usNumberFormat.format(rs.getDouble(7)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(7)),
							usNumberFormat.format(rs.getDouble(8)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(8)),
							usNumberFormat.format(rs.getDouble(9)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(9)),
							usNumberFormat.format(rs.getDouble(10)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(10)),
							usNumberFormat.format(rs.getDouble(11)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(11)),
							usNumberFormat.format(rs.getDouble(12)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(12)),
							usNumberFormat.format(rs.getDouble(13)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(13)),
							usNumberFormat.format(rs.getDouble(14)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(14)),
							rs.getString(15) == null ? "-" : rs.getString(15)));
		} catch (Exception e) {
			LOG.error("getDeudaTotalSoles " + e.getMessage());
			return null;
		}

		if (getDeuda.isEmpty() || getDeuda == null) {
			return new ArrayList<BiDeudaTotal>();
		} else {
			return getDeuda;
		}
	}

	public List<BiCalificacionRcc> getCalificacionRcc(String dni) {
		List<BiCalificacionRcc> calRcc = new ArrayList<BiCalificacionRcc>();
		try {
			calRcc = jdbcTemplate.query(
					"SELECT ANO,[01],[02],[03],[04],[05],[06],[07],[08],[09],[10],[11],[12],CALIFICACION FROM Tb_Pivot_Calificacion WHERE DOCCIV ='"
							+ dni + "' ORDER BY ANO DESC ",
					(rs, rowNum) -> new BiCalificacionRcc(rs.getString(1) == null ? "-" : rs.getString(1),
							rs.getString(2) == null ? "-" : rs.getString(2),
							rs.getString(3) == null ? "-" : rs.getString(3),
							rs.getString(4) == null ? "-" : rs.getString(4),
							rs.getString(5) == null ? "-" : rs.getString(5),
							rs.getString(6) == null ? "-" : rs.getString(6),
							rs.getString(7) == null ? "-" : rs.getString(7),
							rs.getString(8) == null ? "-" : rs.getString(8),
							rs.getString(9) == null ? "-" : rs.getString(9),
							rs.getString(10) == null ? "-" : rs.getString(10),
							rs.getString(11) == null ? "-" : rs.getString(11),
							rs.getString(12) == null ? "-" : rs.getString(12),
							rs.getString(13) == null ? "-" : rs.getString(13),
							rs.getString(14) == null ? "-" : rs.getString(14)));
		} catch (Exception e) {
			LOG.error("getCalificacionRcc " + e.getMessage());
			return null;
		}

		if (calRcc.isEmpty() || calRcc == null) {
			return new ArrayList<BiCalificacionRcc>();
		} else {
			return calRcc;
		}
	}

	public List<BiCantidadEmpresas> getCantidadEmpresa(String dni) {
		List<BiCantidadEmpresas> cantidad = new ArrayList<BiCantidadEmpresas>();
		try {
			cantidad = jdbcTemplate.query(
					"select * from Tb_Pivot_Empresas where DOCCIV ='" + dni + "' order by ano desc ",
					(rs, rowNum) -> new BiCantidadEmpresas(rs.getString(1) == null ? "-" : rs.getString(1),
							rs.getString(2) == null ? "-" : rs.getString(2),
							rs.getString(3) == null ? "-" : rs.getString(3),
							rs.getString(4) == null ? "-" : rs.getString(5),
							rs.getString(5) == null ? "-" : rs.getString(5),
							rs.getString(6) == null ? "-" : rs.getString(6),
							rs.getString(7) == null ? "-" : rs.getString(8),
							rs.getString(8) == null ? "-" : rs.getString(8),
							rs.getString(9) == null ? "-" : rs.getString(9),
							rs.getString(10) == null ? "-" : rs.getString(10),
							rs.getString(11) == null ? "-" : rs.getString(11),
							rs.getString(12) == null ? "-" : rs.getString(12),
							rs.getString(13) == null ? "-" : rs.getString(13),
							rs.getString(14) == null ? "-" : rs.getString(14)));
		} catch (Exception e) {
			LOG.error("getCantidadEmpresa " + e.getMessage());
			return new ArrayList<BiCantidadEmpresas>();
		}
		if (cantidad.isEmpty() || cantidad == null) {
			return new ArrayList<BiCantidadEmpresas>();
		} else {
			return cantidad;
		}
	}

	public List<BiDatosHistoricos> getHistorico(String dni) {
		List<BiDatosHistoricos> datosHistorio = new ArrayList<BiDatosHistoricos>();
		try {
			datosHistorio = jdbcTemplate.query(
					"SELECT TIPO_EMPRESA,NOM_AGENCIA,REGION,RANGO_DESEMBOLSADO,ESTADO_CIVIL,CAST(EDAD AS VARCHAR(2))AS EDAD,IMP_DESEMBOLSADO, NUM_DIAS_PROM_ATRASO,NUM_DIAS_MOROSO,\r\n"
							+ "NUM_TOT_CUOTAS,FECHA_DESEMBOLSO,FECHA_ULTIMO_PAGO FROM TB_EXCLIENTES_2 WHERE NUM_DOCUMENTO = '"
							+ dni + "'",
					(rs, rowNum) -> new BiDatosHistoricos(rs.getString(1) == null ? "-" : rs.getString(1),
							rs.getString(2) == null ? "-" : rs.getString(2),
							rs.getString(3) == null ? "-" : rs.getString(3),
							rs.getString(4) == null ? "-" : rs.getString(4),
							rs.getString(5) == null ? "-" : rs.getString(5),
							rs.getString(6) == null ? "-" : rs.getString(6),
							usNumberFormat.format(rs.getDouble(7)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(7)),
							rs.getString(8) == null ? "-" : rs.getString(8),
							rs.getString(9) == null ? "-" : rs.getString(9),
							rs.getString(10) == null ? "-" : rs.getString(10),
							rs.getString(11) == null ? "-" : rs.getString(11),
							rs.getString(12) == null ? "-" : rs.getString(12)));

		} catch (Exception e) {
			LOG.error("getHistorico " + e.getMessage());
			return new ArrayList<BiDatosHistoricos>();
		}

		if (datosHistorio.isEmpty() || datosHistorio == null) {
			return new ArrayList<BiDatosHistoricos>();
		} else {
			return datosHistorio;
		}
	}

	public List<BiTipoCuentaUltimoPeriodo> getTiposCuentaUltimoPeriodo(String dni) {
		List<BiTipoCuentaUltimoPeriodo> tipoCuentaUltimo = new ArrayList<BiTipoCuentaUltimoPeriodo>();
		try {
			tipoCuentaUltimo = jdbcTemplate.query("DECLARE @ANO AS VARCHAR(4) ='2021'\r\n"
					+ "DECLARE @MES AS VARCHAR (2) = '10'\r\n" + "PRINT @ANO\r\n" + "PRINT @MES use H_RCC_HIST\r\n"
					+ "\r\n" + "SELECT NOM_EMPRESA,SALDO,CODCTA\r\n"
					+ ",CASE WHEN codcta LIKE '14_102%' THEN 'CREDITOS A MICROEMPRESA'\r\n"
					+ "when codcta LIKE '14_10302%' THEN 'TARJETAS DE CRÉDITO'\r\n"
					+ "WHEN codcta LIKE '14_103%' THEN 'CREDITOS DE CONSUMO'\r\n"
					+ "WHEN codcta LIKE '14_104%' THEN 'CREDITOS HIPOTECARIO PARA VIVIENDA'\r\n"
					+ "WHEN CODCTA LIKE '14_3%' THEN 'CRÉDITOS REESTRUCTURADOS'\r\n"
					+ "WHEN CODCTA LIKE '14_4%' THEN 'CRÉDITOS REFINANCIADOS'\r\n"
					+ "WHEN CODCTA LIKE '14_5%' THEN 'CRÉDITOS VENCIDOS'\r\n"
					+ "WHEN CODCTA LIKE '14_5%' THEN 'CRÉDITOS EN COBRANZA JUDICIAL'\r\n"
					+ "WHEN CODCTA LIKE '81_302%' THEN 'CRÉDITOS EN COBRANZA JUDICIAL'\r\n"
					+ "WHEN CODCTA LIKE '81_302%' THEN 'CUENTAS INCOBRABLES CASTIGADAS'\r\n"
					+ "when CODCTA LIKE '14_111%'  THEN   'CRÉDITOS A GRANDES EMPRESAS'\r\n"
					+ "when CODCTA LIKE '14_113%'  THEN   'CRÉDITOS A PEQUEÑAS EMPRESAS'\r\n" + "\r\n"
					+ "END  AS TIPO_CREDITO \r\n" + "FROM data_mercados WHERE NUM_DOCUMENTO='" + dni
					+ "' AND MES=@MES AND ANO=@ANO and-- SUBSTRING(A.codcta,3,1) = 2 AND\r\n"
					+ "(codcta LIKE '14_1%' OR   codcta LIKE '14_3%' OR codcta LIKE '14_4%' OR codcta LIKE '14_5%' OR codcta LIKE '14_6%' OR codcta LIKE '81_302%')",
					// and APE_MATERNO is not null
					(rs, rowNum) -> new BiTipoCuentaUltimoPeriodo(rs.getString(1) == null ? "-" : rs.getString(1),
							// rs.getString(2) == null ? "-" : rs.getString(2),
							usNumberFormat.format(rs.getDouble(2)) == null ? "-"
									: usNumberFormat.format(rs.getDouble(2)),
							rs.getString(3) == null ? "-" : rs.getString(3),
							rs.getString(4) == null ? "-" : rs.getString(4)));
		} catch (Exception e) {
			LOG.error("getTiposCuentaUltimoPeriodo " + e.getMessage());
			return new ArrayList<BiTipoCuentaUltimoPeriodo>();
		}

		if (tipoCuentaUltimo.isEmpty() || tipoCuentaUltimo == null) {
			return new ArrayList<BiTipoCuentaUltimoPeriodo>();
		} else {
			return tipoCuentaUltimo;
		}
	}

	public List<BiDeudaLaboral> getDeudaLaboral(String dni) {
		List<BiDeudaLaboral> deudaLaboral = new ArrayList<BiDeudaLaboral>();
		try {
			deudaLaboral = jdbcTemplate.query(
					"select [DEUDA LABORAL],[DEUDA TRIBUTARIA],[CRÉDITO HIPOTECARIO],[CRÉDITO VEHICULAR] from TB_EXCLIENTES_1 where NUM_DOCUMENTO ='"
							+ dni + "'",
					(rs, rowNum) -> new BiDeudaLaboral(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4)));
		} catch (Exception e) {
			LOG.error("getDeudaLaboral " + e.getMessage());
			return new ArrayList<BiDeudaLaboral>();
		}
		if (deudaLaboral.isEmpty() || deudaLaboral == null) {
			return new ArrayList<BiDeudaLaboral>();
		} else {
			return deudaLaboral;
		}
	}

	public List<BiDireccion> getDireccion(String dni) {
		List<BiDireccion> direccion = new ArrayList<BiDireccion>();
		try {
			direccion = jdbcTemplate.query("SELECT * FROM DIRECCIONES WHERE NUM_DOCUMENTO ='" + dni + "'",
					(rs, rowNum) -> new BiDireccion(rs.getString(1), rs.getString(2)));
		} catch (Exception e) {
			LOG.error("getDireccion " + e.getMessage());
			return new ArrayList<BiDireccion>();
		}
		if (direccion.isEmpty() || direccion == null) {
			return new ArrayList<BiDireccion>();
		} else {
			return direccion;
		}
	}

	public List<BiDatosCliente> getDatosCliente(String dni) {
		List<BiDatosCliente> direccion = new ArrayList<BiDatosCliente>();
		try {
			// "*select distinct NOMBRE_COMPLETO,DOCCIV from data_mercados where
			// DOCCIV='"+dni+"' AND NOMBRE_COMPLETO IS NOT NULL"*/
			direccion = jdbcTemplate.query(
					"select TOP 1 CASE WHEN NOMBRE_COMPLETO IS NULL THEN RAZ_SOC_APE_PAT ELSE NOMBRE_COMPLETO\r\n"
							+ "END AS NOMBRE_COMPLETO,NUM_DOCUMENTO from data_mercados where NUM_DOCUMENTO='" + dni
							+ "'",
					(rs, rowNum) -> new BiDatosCliente(rs.getString(1), rs.getString(2)));
		} catch (Exception e) {
			LOG.error("getDatosClienteOracle " + e.getMessage());
			return new ArrayList<BiDatosCliente>();
		}
		if (direccion.isEmpty() || direccion == null) {
			return new ArrayList<BiDatosCliente>();
		} else {
			return direccion;
		}
	}

	public List<BiVisitaBastaYa> getUltimaVisitaBastaYa(String dni) {
		List<BiVisitaBastaYa> lista = new ArrayList<BiVisitaBastaYa>();
		try {
			lista = jdbcTemplate.query(
					"SELECT   SUPERVISOR,FECHA,TIPO_SUPERVISION,OBSERVACIONES_CREDITO,COMENTARIOS FROM H_RCC_HIST..DNI3 A\r\n"
							+ "LEFT JOIN (SELECT *  FROM VISITAS\r\n"
							+ "A WHERE ORDEN<4) B ON A.NUM_DOCUMENTO=B.NUM_DOCUMENTO_CLI WHERE NUM_DOCUMENTO='" + dni
							+ "'",
					(rs, rowNum) -> new BiVisitaBastaYa(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5)));
		} catch (Exception e) {
			LOG.error("gteUltimaVisitaBastaYa " + e.getMessage());
			return new ArrayList<BiVisitaBastaYa>();
		}
		if (lista.isEmpty() || lista == null) {
			return new ArrayList<BiVisitaBastaYa>();
		} else {
			return lista;
		}
	}

	public List<BiCreditoVigente> getCreditoVigente(String dni) {
		List<BiCreditoVigente> lista = new ArrayList<BiCreditoVigente>();
		try {
			lista = jdbcTemplate.query( "SELECT TIPO_EMPRESA,NOM_AGENCIA,FECHA_DESEMBOLSO, RANGO_DESEMBOLSADO,IMP_DESEMBOLSADO,EDAD,convert(VARCHAR , FECHA_ULTIMO_PAGO,3 ) AS FECHA FROM H_RCC_HIST..TB_EXCLIENTES_2 WHERE NUM_DOCUMENTO='"+dni+"'",
					(rs, rowNum) -> new BiCreditoVigente(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)/*, rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12)*/));
		} catch (Exception e) {
			LOG.error("getCreditoVigente " + e.getMessage());
			//return null;
			return new ArrayList<BiCreditoVigente>();
		}

		/*List<BiCreditoVigente> li = lista.stream().map(vigente -> {
			double sd = Double.parseDouble(vigente.getSaldoDevengado().replace(".", ""));
			double sc = Double.parseDouble(vigente.getSaldoCompensatorio().replace(".", ""));
			double capital = Double.parseDouble(vigente.getCapital().replace(".", ""));
			double desembolso = Double.parseDouble(vigente.getDesembolso().replace(".", ""));
			return new BiCreditoVigente(vigente.getTipoCredito(), vigente.getCredito(), vigente.getSituacion(),
					String.format("%,.0f", desembolso), String.format("%,.0f", capital), String.format("%,.0f", sc),
					String.format("%,.0f", sd), vigente.getCuotas(), vigente.getCuotaPendiente(),
					vigente.getCuotaPagada(), vigente.getNumCreditos(), vigente.getNumMoroso());
			
			return new BiCreditoVigente(vigente.getTipoCredito(), vigente.getCredito(), vigente.getSituacion(),
					vigente.getDesembolso(), vigente.getCapital(), vigente.getSaldoCompensatorio(), vigente.getSaldoDevengado());
		}).collect(Collectors.toList());*/

		if (lista.isEmpty() || lista == null) {
			return new ArrayList<BiCreditoVigente>();
		} else {
			return lista;
		}
		//return null;
	}


}
