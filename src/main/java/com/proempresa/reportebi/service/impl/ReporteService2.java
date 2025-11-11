package com.proempresa.reportebi.service.impl;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proempresa.reportebi.entity.oracle.BiDatosGenerales;
import com.proempresa.reportebi.entity.oracle.ListaGeneradoImprimir;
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
import com.proempresa.reportebi.repository.oracle.DataOracle;
import com.proempresa.reportebi.repository.sql.DataSql;
import com.proempresa.reportebi.service.IReporteService;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ReporteService2  {

	private Logger logger = LoggerFactory.getLogger(ReporteService2.class);
	
	@Autowired
	private DataOracle oracleRepositorio;

	@Autowired
	private DataSql sqlRepositorio;

	
	public ByteArrayInputStream generarPorDni(ListaGeneradoImprimir info) {
		String[] COLUMNs1 = { "RELACIÓN", "NOMBRE", "DNI","CALIFICACIÓN"};
		String[] COLUMNs2 = { "TIPO EMPRESA", "NOM AGENCIA", "FECHA DESEMBOLSO", "RANGO_DESEMBOLSADO", "IMP_DESEMBOLSADO","EDAD", "FECHA_ULTIMO_PAGO" };
		String[] COLUMNs3 = { "AÑO", "01", "02", "03", "04","05","06", "07","08","09","10","11","12","> MONTO","NOM EMPRESA"};
		String[] COLUMNs4 = { "AÑO", "01", "02", "03", "04","05","06", "07","08","09","10","11","12","CALIFICACIÓN"};
		String[] COLUMNs5 = { "AÑO", "01", "02", "03", "04","05","06", "07","08","09","10","11","12","> CANTIDAD"};
		String[] COLUMNs6 = { "NOM EMPRESA", "SALDO", "COD CTA", "TIPO CREDITO"};
		String[] COLUMNs7 = { "DEUDA LABORAL", "DEUDA TRIBUTARIA", "CREDITO HIPOTECARIO", "CREDITO VEHICULAR"};
		String[] COLUMNs8 = { "TIPO" , "DIRECCIÓN"};
		//String[] COLUMNs9 = { "" , "DIRECCIÓN"};
		String[] COLUMNs9 = { "SUPERIOR","FECHA","TIPO SUPERVICIÓN","OBSERVACIONES DE CREDITO","COMENTARIOS"};
		
		//logger.info("dni consultado ", info.get);
		  Document document = new Document();
	        ByteArrayOutputStream out = new ByteArrayOutputStream();
		
		try {

            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(60);
            table.setWidths(new int[]{1, 3, 3,3});

            Font headFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
            PdfPCell hcell;
            
            hcell = new PdfPCell(new Phrase("RELACIÓN", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(hcell);

            hcell = new PdfPCell(new Phrase("NOMBRE", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(hcell);

            hcell = new PdfPCell(new Phrase("DNI", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(hcell);
            
            hcell = new PdfPCell(new Phrase("CALIFICACIÓN", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(hcell);
            
        	for (int i = 0; i < info.getListaDataImprimir().size(); i++) {
        		
        		for (BiDatosCliente dc : info.getListaDataImprimir().get(i).getDatoCliente()) {
        			 PdfPCell cell;
                     cell = new PdfPCell(new Phrase(dc.getRelacion()));
                     cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                     cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                     table.addCell(cell);

                     cell = new PdfPCell(new Phrase(dc.getNombre()));
                     cell.setPaddingLeft(5);
                     cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                     cell.setHorizontalAlignment(Element.ALIGN_LEFT);
                     table.addCell(cell);

                     cell = new PdfPCell(new Phrase(dc.getDni()));
                     cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                     cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                     cell.setPaddingRight(5);
                     table.addCell(cell);
                     
                     cell = new PdfPCell(new Phrase(dc.getCalificacion()));
                     cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                     cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                     cell.setPaddingRight(5);
                     table.addCell(cell);
				}
        		
        		
        	}
        	
            PdfWriter.getInstance(document, out);
            document.open();
            document.add(table);

            document.close();

        } catch (DocumentException ex) {

            logger.error("Error occurred: {0}", ex);
        }
		
	
		return new ByteArrayInputStream(out.toByteArray());
	}

}
