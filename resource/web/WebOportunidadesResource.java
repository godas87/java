package com.example.app.resource.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import com.example.app.dto.parcelamento.VagaDTO;
import com.example.app.service.web.WebOportunidadeService;
import springfox.documentation.annotations.ApiIgnore;

@RestController
@ApiIgnore
@RequestMapping(value = "/oportunidades")
public class WebOportunidadesResource {
	
	@Autowired
	public WebOportunidadeService service;
	
	@ApiOperation(value = "Busca todas as vagas existentes")
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<List<VagaDTO>> findOportunidades() {		
		return ResponseEntity.ok().body(service.findByTipoVaga("TODAS"));
	}
	
	@ApiOperation(value = "Busca uma vaga pelo tipo")
	@RequestMapping(value = "tipoVaga", method = RequestMethod.GET)
	public ResponseEntity<List<VagaDTO>> findByTipoVaga(@RequestParam("tipo") String tipoVaga) {		
		
		return ResponseEntity.ok().body(
				service.findByTipoVaga(tipoVaga));
	}
	
	@RequestMapping(value = "/registerAcesso", method = RequestMethod.GET)
	public ResponseEntity<Void> registerAcessoOportunidade(@RequestParam("idOportunidade") Integer idOportunidade) {		
		
		service.registerAcessoOportunidade(idOportunidade);
		
		return ResponseEntity.noContent().build();
	}

}
