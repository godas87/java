package com.example.app.resource.settings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import com.example.app.dto.logs.AcessoProfissionalDTO;
import com.example.app.model.inscricao.Profissional;
import com.example.app.service.inscricao.ProfissionalService;
import com.example.app.service.logs.LogsService;
import springfox.documentation.annotations.ApiIgnore;

@ApiIgnore
@RestController
@RequestMapping(value ="apps")
public class AppsVersion {
	
	@Autowired
	private LogsService logService;
	
	@Autowired
	private ProfissionalService proService;
	
	@ApiOperation(value = "Verifica a versão atual do Android")
	@RequestMapping(value = "/version/android", method = RequestMethod.GET)
	public ResponseEntity<String> versionAndroid(@RequestParam(value = "id", required = false) Integer id) {
		return ResponseEntity.ok().body(logService.appVersion((id == null) ? 1 : id));
	}

	@ApiOperation(value = "Verifica a versão atual do iOS")
	@RequestMapping(value = "/version/ios", method = RequestMethod.GET)
	public ResponseEntity<String> versionIOS(@RequestParam(value = "id", required = false) Integer id) {
		return ResponseEntity.ok().body(logService.appVersion((id == null) ? 1 : id));
	}
	
	@RequestMapping(value = "/access", method = RequestMethod.GET)
	public ResponseEntity<Void> access(@RequestParam("id") Integer id) {
		
		Profissional p = proService.findById(id);
		
		AcessoProfissionalDTO log = new AcessoProfissionalDTO(null, id, p.getCpf(), 2);
		
		logService.acessoProfissional(log);
		
		return ResponseEntity.ok().build();
	}

}
