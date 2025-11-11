$(document).ready(function() {
	ProcesarImpresion();
});
function ProcesarImpresion() {
	$.ajax({
		url : 'api-reporte/procesar',
		type : 'GET',
		contentType : 'application/json',
		dataType : 'json',
		success : function(data) {
			if (data.success) {
				var i;
				for (i = 0; i <data.objeto.listaDataImprimir.length; ++i) {
					/*console.log(data.objeto.listaDataImprimir[i].datoCliente[i]);
					$.each(data.objeto.listaDataImprimir[i].datoCliente[i], function (key, value){
						$('.contenedor').append(' <div class="row my-2"><div class="col-8"><label>Datos</label><table class="table table-sm table-bordered" id="datoCliente"><thead style="background-color: #32B232"><tr><th>RELACION</th><th>NOMBRE</th><th>DNI</th><th>CALIFICACION</th></tr></thead><tbody><tr><td>'+value.relacion+'</td></tr></tbody></table></div></div>');	
					});
					
					$.each(data.objeto.listaDataImprimir[i].datoHistorico[i], function (key, value){
						$('.contenedor').append('<div class="row my-2"><div class="col-12"><label>Datos Históricos con ProEmpresa</label><table class="table table-sm table-bordered" id="datoHistorico"><thead style="background-color: #32B232"><tr><th>TIPO EMPRESA</th><th>AGENCIA</th><th>REGION</th><th>RANGO DESEMBOSLADO</th><th>ESTADO CIVIL</th><th>EDAD</th><th>FECHA DESEMBOLSO</th><th>IMP DESEMBOLSADO</th><th>NUM DIAS PROM ATRADO</th><th>NUM TOT CUOTAS</th><th>FECH ULT PAGO</th></tr><thead><tbody><tr th:each="historico : ${historico}"><td th:text="${historico.tipoEmpresa}"></td><td th:text="${historico.agencia}"></td><td th:text="${historico.region}"></td><td th:text="${historico.rangoDesemolso}"></td><td th:text="${historico.estadoCivil}"></td><td th:text="${historico.edad}"></td><td th:text="${historico.fecDesembolso}"></td><td th:text="${historico.numDiasPromAtrasado}"></td><td th:text="${historico.numTotCuotas}"></td><td th:text="${historico.fecUltimoPago}"></td></tr></tbody></table></div></div>');	
					});*/
				}
			}
		},
		error : function(jqXHR, exception) {
			var msg = '';
			if (jqXHR.status === 0) {
				msg = 'Not connect.\n Verify Network.';
			} else if (jqXHR.status == 404) {
				msg = 'Requested page not found. [404]';
			} else if (jqXHR.status == 500) {
				msg = 'Internal Server Error [500].';
			} else if (exception === 'parsererror') {
				msg = 'Requested JSON parse failed.';
			} else if (exception === 'timeout') {
				msg = 'Time out error.';
			} else if (exception === 'abort') {
				msg = 'Ajax request aborted.';
			} else {
				msg = 'Uncaught Error.\n' + jqXHR.responseText;
			}
		}
	});
}