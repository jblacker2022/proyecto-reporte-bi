package com.proempresa.reportebi.apicontroller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.text.ParseException;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.proempresa.reportebi.entity.oracle.ListaGeneradoImprimir;
import com.proempresa.reportebi.mensaje.ApiResponse;
import com.proempresa.reportebi.service.BiDatosService;
import com.proempresa.reportebi.service.impl.ReporteService;

@RestController
@RequestMapping("api-reporte/")
public class ApiReporte {

	@Autowired
	private ReporteService reporte;

	@Autowired
	private BiDatosService datoService;

	@GetMapping("procesar")
	public ResponseEntity<ApiResponse> GenerarData() throws ParseException {
		ApiResponse reponse = datoService.ListadoDataParaImpresion();
		return new ResponseEntity<ApiResponse>(reponse, HttpStatus.OK);
	}
	
	@GetMapping("procesar/{dni}")
	public ResponseEntity<ListaGeneradoImprimir> GenerarDataPorDNI(@PathVariable String dni) throws ParseException {
		ListaGeneradoImprimir reponse = datoService.ListaDataGeneradoDni(dni);
		return new ResponseEntity<ListaGeneradoImprimir>(reponse, HttpStatus.OK);
	}
	
	@GetMapping(value= "download/{dni}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
	public ResponseEntity<byte[]> downloadFile(@PathVariable String dni,HttpServletResponse response) throws IOException, ParseException {
		//PdfGenerator generator = new PdfGenerator();
		ListaGeneradoImprimir info =  datoService.ListaDataGeneradoDni(dni);
		//reporte.generarPorDni(info);
		byte[] pdfReport = reporte.generarPorDni(info);
		/*String mimeType = "application/pdf";
		response.setContentType(mimeType);
		response.setHeader("Content-Disposition", String.format("attachment; filename=\"%s\"", "reporte_"+dni+".pdf"));
		response.setContentLength(pdfReport.length);
		ByteArrayInputStream inStream = new ByteArrayInputStream(pdfReport);
		FileCopyUtils.copy(inStream, response.getOutputStream());*/
		return new ResponseEntity<byte []>(pdfReport, HttpStatus.OK);
	}
	
	
	@PostMapping()
	public 	ResponseEntity<?> registroLog(){
		return null;
	}
	
	
}
