package com.proempresa.reportebi.controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.ParseException;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.proempresa.reportebi.entity.oracle.ListaGeneradoImprimir;
import com.proempresa.reportebi.service.BiDatosService;

@Controller
public class GestionReporte {

	
	@Autowired
	ServletContext servletContext;

	private final TemplateEngine templateEngine;

	public GestionReporte(TemplateEngine templateEngine) {
		this.templateEngine = templateEngine;
	}
	
	@Autowired
	private BiDatosService data;

	@GetMapping("/")
	public String Inicio() {
		return "/inicio.html";
	}

	@GetMapping("/masivo")
	public String ProcesarDocumentos() {
		return "/inicio-grupo.html";
	}

	@GetMapping("/vista-reporte")
	public String GenerarData(Model model) throws ParseException {
		model.addAttribute("data", data.ListaDataGenerado());
		return "/vista-reporte";
	}
	
	@GetMapping("/dni")
	public String GenerarDataDni() {
		return "/inicio-dni";
	}
	
	@GetMapping("/vista-reporte-dni/{dni}")
	public String GenerarDataDni(Model model, @PathVariable String dni) throws ParseException {
		model.addAttribute("data", data.ListaDataGeneradoDni(dni));
		model.addAttribute("id","1");
		return "/vista-reporte-dni";
	}
	
	@RequestMapping(path = "/pdf/{dni}")
	public ResponseEntity<?> getPDF(@PathVariable String dni,HttpServletRequest request, HttpServletResponse response) throws IOException, ParseException {
		ListaGeneradoImprimir info =  data.ListaDataGeneradoDni(dni);
		
		WebContext context = new WebContext(request, response, servletContext);
		context.setVariable("data", info);
		String orderHtml = templateEngine.process("/vista-reporte-dni", context);
		ByteArrayOutputStream target = new ByteArrayOutputStream();
		ConverterProperties converterProperties = new ConverterProperties();
		converterProperties.setBaseUri("http://localhost:4500");
		HtmlConverter.convertToPdf(orderHtml, target, converterProperties);
		byte[] bytes = target.toByteArray();
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF).body(bytes);
	}
	
}
