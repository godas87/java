package com.example.app.resource.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import com.example.app.model.web.ConveniosEmpresas;
import com.example.app.model.web.ConveniosWeb;
import com.example.app.model.web.ItemListaConvenios;
import com.example.app.service.web.ConveniosWebService;
import springfox.documentation.annotations.ApiIgnore;

@RestController
@ApiIgnore
@RequestMapping(value = "/convenios")

public class ConveniosWebResource {

	@Autowired
	private ConveniosWebService conveniosWebService;
	
	@ApiOperation(value = "Busca os benefícios de um convênio")
	@RequestMapping(value = "/beneficios", method = RequestMethod.GET)
	public ResponseEntity<List<ConveniosWeb>> getBeneficios(){
		
		List<ConveniosWeb> conveniosAtivos = this.conveniosWebService.getConvenios();
		
		return ResponseEntity.ok().body(conveniosAtivos);
	}
	
	@ApiOperation(value = "Busca as empresas com convênio ativo")
	@RequestMapping(value = "/empresas",method = RequestMethod.GET)
	public ResponseEntity< List<ConveniosEmpresas>> getEmpresasComConvenioAtivo() {

		List<ConveniosEmpresas> conveniosEmpresas = this.conveniosWebService.getNomefantasia();
		
		return ResponseEntity.ok().body(conveniosEmpresas);

	}

	@ApiOperation(value = "Busca as áreas de atuação de um convênio")
	@RequestMapping(value ="/areasatuacao", method = RequestMethod.GET)
	public ResponseEntity<List<ItemListaConvenios>> getAreasDeAtuacao() {
		return ResponseEntity.ok().body(this.conveniosWebService.getAreasDeAtuacao());
	}
	
}
