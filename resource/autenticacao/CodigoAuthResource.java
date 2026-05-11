package com.example.app.resource.autenticacao;

import io.swagger.annotations.ApiOperation;
import javassist.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.app.dto.autenticacao.Auth2faDTO;
import com.example.app.model.autenticacao.CodigoAuth;
import com.example.app.service.autenticacao.Auth2faService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping(value = "/autenticacao/2fa")
public class CodigoAuthResource {

    @Autowired
    private Auth2faService auth2faService;


    @PostMapping("/codigo")
    @ApiOperation(value = "Gerar código de autenticação de dois fatores")
    public ResponseEntity<String> authProfissional2fa(@RequestBody Auth2faDTO auth2faDTO) throws NotFoundException {
        return auth2faService.gerarCodigoAuth(auth2faDTO);
    }

    @GetMapping("/validar-codigo")
    public ResponseEntity<String> verificarCodigo(@RequestParam(value = "codigo", required = false) String codigo, @RequestParam(value = "id", required = false) Integer id) {
        if(codigo == null || codigo.isEmpty()) {
            if(id == null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Código e ID são obrigatórios.");
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Código é obrigatório.");
        }

        if(id == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ID é obrigatório.");
        }

        List<CodigoAuth> codigosPorId = auth2faService.obterTodosCodigosPorId(id);

        if(codigosPorId.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Código inválido.");
        }

        Date agora = new Date();
        for(CodigoAuth codigoAutenticacao : codigosPorId){
            if(codigoAutenticacao.getCodigoAuth().equals(codigo)){
                if(codigoAutenticacao.getDtExpiracao().before(agora)){
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Código expirado.");
                }
                return ResponseEntity.ok("Autenticação realizada com sucesso!");
            }
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Código inválido.");
    }
    }


