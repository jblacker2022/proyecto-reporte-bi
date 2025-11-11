package com.proempresa.reportebi.repository.oracle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.proempresa.reportebi.entity.sql.BiDatosCliente;


@Repository
public class DataOracle {
	
	@Autowired
	JdbcTemplate  jdbcTemplate;

	public List<BiDatosCliente> getDatosCliente (String dni){
		List<BiDatosCliente> cliente = jdbcTemplate.query("SELECT * FROM OPENQUERY([PROD] , '\r\n" + 
				"--DATOS DEL CLIENTE Y SU CONYUGUE(EN CASO TUVIERA)\r\n" + 
				"select ct.nom_cli as nombre,mt.num_doc_per as dni,''TITULAR'' AS RELACION,\r\n" + 
				"CASE\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF4)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF3)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF2)/100 >=20 THEN ''ALTO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF1)/100 >=20 THEN ''MEDIO''\r\n" + 
				" WHEN TO_NUMBER(rcc.CALIF0)/100 >=20 THEN ''BAJO''\r\n" + 
				"ELSE '' '' END CALIFICACION                                                          \r\n" + 
				"from  mae_cli ct  --TITULAR\r\n" + 
				"inner join mae_doc_cli mt on ct.cod_empresa=mt.cod_empresa and ct.cod_cli=mt.cod_cli\r\n" + 
				"left join RCC01 rcc ON mt.num_doc_per=rcc.docciv\r\n" + 
				"where mt.cod_empresa=''0001'' and mt.num_doc_per=''"+dni+"''\r\n" + 
				"UNION ALL\r\n" + 
				"select f_bus_datos_cli(ct.cod_cli_conyuge,''9'') as nom_conyugue,CASE WHEN ct.cod_cli_conyuge IS NULL THEN '' '' ELSE f_bus_datos_cli(ct.cod_cli_conyuge,''45'') END as dni_conyugue,''CONYUGUE'' AS RELACION,\r\n" + 
				"CASE\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF4)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF3)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF2)/100 >=20 THEN ''ALTO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF1)/100 >=20 THEN ''MEDIO''\r\n" + 
				"WHEN TO_NUMBER(rcc.CALIF0)/100 >=20 THEN ''BAJO''\r\n" + 
				"ELSE '' '' END CALIFICACION  \r\n" + 
				"from  mae_cli ct  --CONYUGUE\r\n" + 
				"inner join mae_doc_cli mt on ct.cod_empresa=mt.cod_empresa and ct.cod_cli=mt.cod_cli\r\n" + 
				"LEFT JOIN  RCC01 rcc ON f_bus_datos_cli(ct.cod_cli_conyuge,''45'')=rcc.docciv\r\n" + 
				"where mt.cod_empresa=''0001'' and mt.num_doc_per=''"+dni+"''\r\n" + 
				"-----------\r\n" + 
				"UNION ALL\r\n" + 
				"-----------\r\n" + 
				"--CUANDO TIENE ANEXADO GARANTIAS DE TIPO DECLARACION JURADA\r\n" + 
				"select cf.nom_cli as nombre,mf.num_doc_per as dni,''FIADOR'' AS RELACION,\r\n" + 
				"CASE\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF4)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF3)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF2)/100 >=20 THEN ''ALTO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF1)/100 >=20 THEN ''MEDIO''\r\n" + 
				"WHEN TO_NUMBER(rcc.CALIF0)/100 >=20 THEN ''BAJO''\r\n" + 
				"ELSE '' '' END CALIFICACION\r\n" + 
				"\r\n" + 
				"from gar_garantia_solicitud t    --AVAL O FIADOR\r\n" + 
				"inner join gar_decla_jurada j on t.cod_empresa=j.cod_empresa and t.cod_tip_garantia=j.cod_tip_garantia and t.cod_garantia=j.cod_garantia\r\n" + 
				"inner join cre_pro_cre d on t.cod_empresa=d.cod_empresa and t.cod_pro_cre=d.cod_pro_cre\r\n" + 
				"inner join mae_cli ct on d.cod_empresa=ct.cod_empresa and d.cod_cli=ct.cod_cli\r\n" + 
				"inner join mae_doc_cli mt on ct.cod_empresa=mt.cod_empresa and ct.cod_cli=mt.cod_cli\r\n" + 
				"--Enlanzando con los datos del fiador\r\n" + 
				"inner join mae_cli cf on j.cod_empresa=cf.cod_empresa and j.cod_cli=cf.cod_cli\r\n" + 
				"inner join mae_doc_cli mf on cf.cod_empresa=mf.cod_empresa and cf.cod_cli=mf.cod_cli\r\n" + 
				"LEFT JOIN RCC01 rcc  ON mf.num_doc_per=rcc.docciv\r\n" + 
				"where mt.cod_empresa=''0001'' and mt.num_doc_per=''"+dni+"'' and mf.num_doc_per<>''"+dni+"''\r\n" + 
				"GROUP BY cf.nom_cli,mf.num_doc_per,cf.cod_cli_conyuge,rcc.calif0,rcc.calif1,rcc.calif2,rcc.calif3,rcc.calif4\r\n" + 
				"UNION ALL\r\n" + 
				"select bt.apa_ben||'' ''||bt.ama_ben||'' ''||bt.nom_ben as nombre,bt.nro_doc_ben as dni,det.des_larga AS RELACION,\r\n" + 
				"CASE\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF4)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF3)/100 >=20 THEN ''EXTREMO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF2)/100 >=20 THEN ''ALTO''\r\n" + 
				"  WHEN TO_NUMBER(rcc.CALIF1)/100 >=20 THEN ''MEDIO''\r\n" + 
				"WHEN TO_NUMBER(rcc.CALIF0)/100 >=20 THEN ''BAJO''\r\n" + 
				"ELSE '' '' END CALIFICACION\r\n" + 
				"from gar_garantia_solicitud t    --VINCULOS\r\n" + 
				"inner join gar_decla_jurada j on t.cod_empresa=j.cod_empresa and t.cod_tip_garantia=j.cod_tip_garantia and t.cod_garantia=j.cod_garantia\r\n" + 
				"inner join cre_pro_cre d on t.cod_empresa=d.cod_empresa and t.cod_pro_cre=d.cod_pro_cre\r\n" + 
				"inner join mae_cli ct on d.cod_empresa=ct.cod_empresa and d.cod_cli=ct.cod_cli\r\n" + 
				"inner join mae_doc_cli mt on ct.cod_empresa=mt.cod_empresa and ct.cod_cli=mt.cod_cli\r\n" + 
				"inner join mae_benef bt on ct.cod_empresa=bt.cod_empresa and ct.cod_cli=bt.cod_cli\r\n" + 
				"inner join mae_Tabla_Det det on bt.tip_par=det.cod_tabla and det.tip_Tabla=''CLITIP_PAR''\r\n" + 
				"left join RCC01 rcc  ON bt.nro_doc_ben=rcc.docciv\r\n" + 
				"where mt.cod_empresa=''0001'' and mt.num_doc_per=''"+dni+"''  and det.ind_estado_act=''S''\r\n" + 
				"GROUP BY bt.apa_ben,bt.ama_ben,bt.nom_ben,bt.nro_doc_ben,det.des_larga,rcc.calif0,rcc.calif1,rcc.calif2,rcc.calif3,rcc.calif4');",
				(rs,rowNum)-> new BiDatosCliente(rs.getString(1), rs.getString(2),rs.getString(3),rs.getString(4)));
		if(cliente.isEmpty()) {
			System.out.println("No Existe el cliente");
			return null;
		}else {
			return cliente;
		}
	}
}
