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
import com.proempresa.reportebi.service.HeaderFooterPageEvent;
import com.proempresa.reportebi.service.IReporteService;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.html.WebColors;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.PageSize;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ReporteService implements IReporteService {

	private Logger logger = LoggerFactory.getLogger(ReporteService.class);

	@Autowired
	private DataOracle oracleRepositorio;

	@Autowired
	private DataSql sqlRepositorio;

	@Override
	public ListaGeneradoImprimir ListaDataGeneradoDni(String dni) {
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
				List<BiTipoCuentaUltimoPeriodo> getTiposCuentaUltimoPeriodo = sqlRepositorio
						.getTiposCuentaUltimoPeriodo(dni);
				List<BiDireccion> getDireccion = sqlRepositorio.getDireccion(dni);
				List<BiVisitaBastaYa> getVisita = sqlRepositorio.getUltimaVisitaBastaYa(dni);
				List<BiCreditoVigente> getCreVigente = sqlRepositorio.getCreditoVigente(dni);
				datosGenerales = new BiDatosGenerales(getDatosCliente, getHistorico, getDeudaTotalSoles,
						getCalificacionRcc, getCantidadEmpresa, getDeudaLaboral, getTiposCuentaUltimoPeriodo,
						getDireccion, getVisita, getCreVigente);
				lista.add(datosGenerales);
				generado = new ListaGeneradoImprimir(lista);
				
				if (getDatosCliente == null) {
					return new ListaGeneradoImprimir();
				}
			} else {
				return new ListaGeneradoImprimir();
			}
		} catch (Exception e) {
			logger.error("[BiDatosService-ListaGeneradoImprimir ] - " + e.getMessage());
			return new ListaGeneradoImprimir();
		}
		return generado;
	}

	@Override
	public byte[] generarPorDni(ListaGeneradoImprimir info) {
		Document document = new Document(PageSize.A4, 20, 20, 100, 60);
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		//PdfWriter writer = null;
		try {
			Font font = FontFactory.getFont("Arial");
			font.setSize(7);
			Font font1 = new Font(Font.FontFamily.HELVETICA, 50, Font.BOLD | Font.UNDERLINE);
			Font font3 = new Font(Font.FontFamily.TIMES_ROMAN, 15);
			Font headFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
			headFont.setSize(6);
			// headFont.setColor(new BaseColor(0, 0, 255));
			String imageFile = "https://www.proempresa.com.pe/images/logo-proempresa.png";
			/*Image image = Image.getInstance(new URL(imageFile));
			image.scaleToFit(90f, 90f);*/
			HeaderFooterPageEvent event = new HeaderFooterPageEvent();
			PdfWriter.getInstance(document, out).setPageEvent(event);
			document.open();
			PdfPTable table = new PdfPTable(4);
			table.setWidths(new int[] { 3, 4, 3, 3 });
			table.setSpacingBefore(10f);
			table.setSpacingAfter(10f);
			table.setWidthPercentage(100);
			PdfPCell cell;
			cell = new PdfPCell(new Phrase("DATOS DE CLIENTE", headFont));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(Rectangle.NO_BORDER);
		    cell.setColspan(4);
		    table.addCell(cell);
		    cell = new PdfPCell(new Phrase("RELACIÓN", headFont));
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table.addCell(cell);
			cell = new PdfPCell(new Phrase("NOMBRE", headFont));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table.addCell(cell);
			cell = new PdfPCell(new Phrase("DNI", headFont));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table.addCell(cell);
			cell = new PdfPCell(new Phrase("CALIFICACIÓN", headFont));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table.addCell(cell);

			PdfPTable table2 = new PdfPTable(7);
			table2.setWidthPercentage(100);
			table2.setWidths(new int[] { 3, 4, 3, 3, 3, 3, 3 });
			table.setSpacingBefore(10f);
			table.setSpacingAfter(10f);
			
			PdfPCell cell2;
			cell2 = new PdfPCell(new Phrase("ÚLTIMO CREDITO", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell2.setBorder(Rectangle.NO_BORDER);
			cell2.setColspan(7);
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("TIPO EMPRESA", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("AGENCIA", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("FECHA DESEMBOLSO", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("RANGO DESEMBOLSADO", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("IMP DESEMBOLSADO", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("EDAD", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);
			cell2 = new PdfPCell(new Phrase("FECHA ÚLTIMO PAGO", headFont));
			cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell2.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table2.addCell(cell2);

			// DEUDA EN SOLES
			PdfPTable table3 = new PdfPTable(15);
			table3.setWidthPercentage(100);
			table3.setWidths(new float[] { 0.4F, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f,0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.6f, 1f });
			table3.setSpacingBefore(10f);
			table3.setSpacingAfter(10f);
			
			PdfPCell cell3;
			cell3 = new PdfPCell(new Phrase("DEUDA EN SOLES", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell3.setBorder(Rectangle.NO_BORDER);
			cell3.setColspan(15);
			table3.addCell(cell3);
			cell3 = new PdfPCell(new Phrase("AÑO", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3 = new PdfPCell(new Phrase("01", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3 = new PdfPCell(new Phrase("02", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("03", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("04", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("05", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("06", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("07", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("08", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("09", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("10", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("11", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("12", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("> MONTO", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);
			cell3= new PdfPCell(new Phrase("EMPRESA", headFont));
			cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell3.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table3.addCell(cell3);

			//PdfPTable tableIntermedia = new PdfPTable(2);
			//tableIntermedia.setWidths(new int[] { 50, 50 });

			PdfPTable table4 = new PdfPTable(14);
			table4.setWidthPercentage(100);
			table4.setWidths(new float[]  { 0.4f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.6f });
			table4.setSpacingBefore(10f);
			table4.setSpacingAfter(10f);
			
			PdfPCell cell4;
			cell4 = new PdfPCell(new Phrase("CLASIFICACIÓN RCC", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell4.setBorder(Rectangle.NO_BORDER);
			cell4.setColspan(14);
			table4.addCell(cell4);
			
			cell4= new PdfPCell(new Phrase("AÑO", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("01", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("02", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("03", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("04", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("05", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("06", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("07", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("08", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("09", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("10", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4 = new PdfPCell(new Phrase("11", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("12", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			cell4= new PdfPCell(new Phrase("CALIFICACIÓN", headFont));
			cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell4.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table4.addCell(cell4);
			//tableIntermedia.addCell(new PdfPCell(table4));
			
			PdfPTable table5 = new PdfPTable(14);
			table5.setWidthPercentage(100);
			table4.setWidths(new float[]  { 0.4f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.3f, 0.9f});
			table5.setSpacingBefore(10f);
			table5.setSpacingAfter(10f);
			
			PdfPCell cell5;
			cell5 = new PdfPCell(new Phrase("CANTIDAD EMPRESAS", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell5.setBorder(Rectangle.NO_BORDER);
			cell5.setColspan(14);
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("AÑO", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("01", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("02", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("03", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("04", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("05", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("06", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("07", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("08", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("09", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("10", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("11", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase("12", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			cell5 = new PdfPCell(new Phrase(">CANTIDAD", headFont));
			cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell5.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table5.addCell(cell5);
			//tableIntermedia.addCell(new PdfPCell(table5));

			PdfPTable table6 = new PdfPTable(4);
			table6.setWidthPercentage(100);
			table6.setWidths(new int[] { 3, 3, 3, 3 });
			table6.setSpacingBefore(10f);
			table6.setSpacingAfter(10f);
			
			PdfPCell cell6 ;
			cell6 = new PdfPCell(new Phrase("RCC", headFont));
			cell6.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell6.setBorder(Rectangle.NO_BORDER);
			cell6.setColspan(4);
			table6.addCell(cell6);
			cell6 = new PdfPCell(new Phrase("EMPRESA", headFont));
			cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell6.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table6.addCell(cell6);
			cell6 = new PdfPCell(new Phrase("SALDO", headFont));
			cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell6.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table6.addCell(cell6);
			cell6 = new PdfPCell(new Phrase("COD CTA", headFont));
			cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell6.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table6.addCell(cell6);
			cell6 = new PdfPCell(new Phrase("TIPO CREDITO", headFont));
			cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell6.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table6.addCell(cell6);
			
			// DEUDA LABORAL
			PdfPTable table7 = new PdfPTable(4);
			table7.setWidthPercentage(100);
			table7.setWidths(new int[] { 3, 3, 3, 3 });
			table7.setSpacingBefore(10f);
			table7.setSpacingAfter(10f);
			
			PdfPCell cell7 ;
			cell7 = new PdfPCell(new Phrase("DEUDA LABORAL", headFont));
			cell7.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell7.setBorder(Rectangle.NO_BORDER);
			cell7.setColspan(4);
			table7.addCell(cell7);

			cell7 = new PdfPCell(new Phrase("DEUDA LABORAL", headFont));
			cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell7.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table7.addCell(cell7);
			cell7 = new PdfPCell(new Phrase("DEUDA TRIBUTARIA", headFont));
			cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell7.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table7.addCell(cell7);
			cell7 = new PdfPCell(new Phrase("CREDITO HIPOTECARIO", headFont));
			cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell7.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table7.addCell(cell7);
			cell7 = new PdfPCell(new Phrase("CREDITO VEHICULAR", headFont));
			cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell7.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table7.addCell(cell7);

			PdfPTable table8 = new PdfPTable(2);
			table8.setWidthPercentage(100);
			table8.setWidths(new int[] { 3, 4 });
			table8.setSpacingBefore(10f);
			table8.setSpacingAfter(10f);
			
			PdfPCell cell8;
			cell8 = new PdfPCell(new Phrase("DIRECCION", headFont));
			cell8.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell8.setBorder(Rectangle.NO_BORDER);
			cell8.setColspan(2);
			table8.addCell(cell8);
			
			cell8 = new PdfPCell(new Phrase("TIPO", headFont));
			cell8.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell8.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table8.addCell(cell8);
			cell8 = new PdfPCell(new Phrase("EMPRESA", headFont));
			cell8.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell8.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table8.addCell(cell8);

			// BASTA YA
			PdfPTable table9 = new PdfPTable(5);
			table9.setWidthPercentage(100);
			table9.setWidths(new float[]  { 1f, 0.4f, 0.4f, 0.8f, 0.8f});
			table9.setSpacingBefore(10f);
			table9.setSpacingAfter(10f);
			PdfPCell cell9;
			cell9 = new PdfPCell(new Phrase("BASTA YA", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell9.setBorder(Rectangle.NO_BORDER);
			cell9.setColspan(5);
			table9.addCell(cell9);
			cell9 = new PdfPCell(new Phrase("SUPERVISOR", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell9.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table9.addCell(cell9);
			cell9 = new PdfPCell(new Phrase("FECHA", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell9.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table9.addCell(cell9);
			cell9 = new PdfPCell(new Phrase("TIPO SUPERVICION", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell9.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table9.addCell(cell9);
			cell9 = new PdfPCell(new Phrase("OBSERVACIONES CREDITO", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell9.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table9.addCell(cell9);
			cell9 = new PdfPCell(new Phrase("COMENTARIOS", headFont));
			cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell9.setBackgroundColor(WebColors.getRGBColor("#E2E2E2"));
			table9.addCell(cell9);
			

			for (int i = 0; i < info.getListaDataImprimir().size(); i++) {
				//DATOS CLIENTE
				for (BiDatosCliente dc : info.getListaDataImprimir().get(i).getDatoCliente()) {
					cell = new PdfPCell(new Phrase(dc.getRelacion(), font));
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);

					cell = new PdfPCell(new Phrase(dc.getNombre(), font));
					cell.setPaddingLeft(5);
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);

					cell = new PdfPCell(new Phrase(dc.getDni(), font));
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell.setPaddingRight(5);
					table.addCell(cell);

					cell = new PdfPCell(new Phrase(dc.getCalificacion(), font));
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell.setPaddingRight(5);
					table.addCell(cell);
				}

				//ULTIMO CREDITO
				for (BiDatosHistoricos dh : info.getListaDataImprimir().get(i).getDatoHistorico()) {
					cell2 = new PdfPCell(new Phrase(dh.getTipoEmpresa(), font));
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					table2.addCell(cell2);

					cell2 = new PdfPCell(new Phrase(dh.getAgencia(), font));
					cell2.setPaddingLeft(5);
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					table2.addCell(cell2);

					cell2 = new PdfPCell(new Phrase(dh.getFecDesembolso(), font));
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell2.setPaddingRight(5);
					table2.addCell(cell2);

					cell = new PdfPCell(new Phrase(dh.getRangoDesembolso(), font));
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell.setPaddingRight(5);
					table2.addCell(cell);

					cell2 = new PdfPCell(new Phrase(dh.getImpDesembolso(), font));
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell2.setPaddingRight(5);
					table2.addCell(cell2);

					cell2 = new PdfPCell(new Phrase(dh.getEdad(), font));
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell2.setPaddingRight(5);
					table2.addCell(cell2);

					cell2 = new PdfPCell(new Phrase(dh.getFecUltimoPago(), font));
					cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
					cell2.setPaddingRight(5);
					table2.addCell(cell2);
				}

				// DEUDA TOTAL SOLES
				for (BiDeudaTotal dt : info.getListaDataImprimir().get(i).getDatoDeudaTotal()) {
					
					cell3 = new PdfPCell(new Phrase(dt.getAnio(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getUno(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getDos(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getTres(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getCuatro(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getCinco(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getSeis(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getSiete(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getOcho(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getNueve(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getDiez(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getOnce(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getDoce(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getMayorMonto(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);

					cell3 = new PdfPCell(new Phrase(dt.getNomEmpresa(), font));
					cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
					table3.addCell(cell3);
				}

				// CLASIFICACIÓN RCC
				for (BiCalificacionRcc crcc : info.getListaDataImprimir().get(i).getDatoCalificionRcc()) {
					cell4 = new PdfPCell(new Phrase(crcc.getAnio(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getUno(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getDos(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getTres(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getCuatro(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getCinco(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getSeis(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell = new PdfPCell(new Phrase(crcc.getSiete(), font));
					cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell);

					cell4 = new PdfPCell(new Phrase(crcc.getOcho(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getNueve(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getDiez(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getOnce(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getDoce(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);

					cell4 = new PdfPCell(new Phrase(crcc.getCalificacion(), font));
					cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
					table4.addCell(cell4);
				}
				// CLASIFICACION RCC

				// CANTIDAD EMPRESAS
				for (BiCantidadEmpresas ce : info.getListaDataImprimir().get(i).getDatoCantidadEmpresa()) {
					cell5 = new PdfPCell(new Phrase(ce.getAnio(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getUno(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getDos(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getTres(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getCuatro(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getCinco(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getSeis(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getSiete(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getOcho(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getNueve(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getDiez(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getOnce(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getDoce(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

					cell5 = new PdfPCell(new Phrase(ce.getMayorCantidad(), font));
					cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
					table5.addCell(cell5);

				}
				// CANTIDAD EMPRESAS

				// RCC
				for (BiTipoCuentaUltimoPeriodo tcup : info.getListaDataImprimir().get(i)
						.getDatoTipoCuentaUltimoPeriodo()) {
					cell6 = new PdfPCell(new Phrase(tcup.getNomEmpresa(), font));
					cell6.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell6.setHorizontalAlignment(Element.ALIGN_LEFT);
					table6.addCell(cell6);
					cell6 = new PdfPCell(new Phrase(tcup.getSaldo(), font));
					cell6.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table6.addCell(cell6);
					cell6 = new PdfPCell(new Phrase(tcup.getCodCuota(), font));
					cell6.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell6.setHorizontalAlignment(Element.ALIGN_LEFT);
					table6.addCell(cell6);
					cell6 = new PdfPCell(new Phrase(tcup.getTipoCredito(), font));
					cell6.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell6.setHorizontalAlignment(Element.ALIGN_LEFT);
					table6.addCell(cell6);
				}
				// RCC

				// DEUDA LABORAL
				for (BiDeudaLaboral dl : info.getListaDataImprimir().get(i).getDatoDeudaLaboral()) {
					cell7 = new PdfPCell(new Phrase(dl.getDeudaLaboral(), font));
					cell7.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell7.setHorizontalAlignment(Element.ALIGN_LEFT);
					table7.addCell(cell7);

					cell7 = new PdfPCell(new Phrase(dl.getDeudaTributaria(), font));
					cell7.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell7.setHorizontalAlignment(Element.ALIGN_LEFT);
					table7.addCell(cell7);

					cell7 = new PdfPCell(new Phrase(dl.getCreditoHipotecario(), font));
					cell7.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell7.setHorizontalAlignment(Element.ALIGN_LEFT);
					table7.addCell(cell7);

					cell7 = new PdfPCell(new Phrase(dl.getCreditoVehicular(), font));
					cell7.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell7.setHorizontalAlignment(Element.ALIGN_LEFT);
					table7.addCell(cell7);
				}
				// DEUDA LABORAL

				// DIRECCION DE CLIENTE
				for (BiDireccion d : info.getListaDataImprimir().get(i).getDatoDireccion()) {
					cell8 = new PdfPCell(new Phrase(d.getTipo(), font));
					cell8.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell8.setHorizontalAlignment(Element.ALIGN_LEFT);
					table8.addCell(cell8);

					cell8 = new PdfPCell(new Phrase(d.getDireccion(), font));
					cell8.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell8.setHorizontalAlignment(Element.ALIGN_LEFT);
					table8.addCell(cell8);
				}
				// DIRECCION DE CLIENTE

				// BASTA YAA
				for (BiVisitaBastaYa bya : info.getListaDataImprimir().get(i).getUltimaVisitaBastaYa()) {
					cell9 = new PdfPCell(new Phrase(bya.getSupervisor(), font));
					cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
					table9.addCell(cell9);
					cell9 = new PdfPCell(new Phrase(bya.getFecha(), font));
					cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
					table9.addCell(cell9);
					cell9 = new PdfPCell(new Phrase(bya.getTipoSupervisor(), font));
					cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
					table9.addCell(cell9);
					cell9 = new PdfPCell(new Phrase(bya.getObservacionCredito(), font));
					cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
					table9.addCell(cell9);
					cell9 = new PdfPCell(new Phrase(bya.getComentarios(), font));
					cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
					cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
					table9.addCell(cell9);
				}
				// BASTA YA

			}

			document.add(table);
			document.add(table2);
			document.add(table3);
			document.add(table4);
			document.add(table5);
			document.add(table6);
			document.add(table7);
			document.add(table8);
			document.add(table9);
			//document.add(tableIntermedia);
			
		
			document.close();
		} catch (DocumentException /*| MalformedURLException */ex) {

			logger.error("Error occurred: {0}", ex);
		}

		return out.toByteArray();

	}

}
