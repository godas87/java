package com.example.app.service.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.app.model.messenger.ProcessamentoSms;
import com.example.app.model.messenger.EnvioSms;
import com.example.app.repository.messenger.ProcessamentoSmsRepository;
import com.example.app.repository.messenger.EnvioSmsRepository;

import java.util.*;

@Service
public class ProcessamentoSmsService {

    @Autowired
    private ProcessamentoSmsRepository repository;

    @Autowired
    private EnvioSmsRepository repositoryRet;

    public ResponseEntity<String> processarSituacaoSms(ProcessamentoSms[] processamentoSms) {
        List<ProcessamentoSms> processamentoSmsList = new ArrayList<>(Arrays.asList(processamentoSms));
        List<String> lstIdsNaoEncontrados = new ArrayList<>();
        StringBuilder mensagem = new StringBuilder();
        boolean msgIdEncontrado = true;

        try {
            Iterator<ProcessamentoSms> iterator = processamentoSmsList.iterator();
            while (iterator.hasNext()) {
                ProcessamentoSms value = iterator.next();
                Optional<EnvioSms> retornoEnvio = repositoryRet.findFirstByMessageid(value.getMessageid());

                if (retornoEnvio.isPresent()) {
                    EnvioSms dados = retornoEnvio.get();
                    value.setRetornoEnvio(dados);
                } else {
                    msgIdEncontrado = false;
                    lstIdsNaoEncontrados.add(value.getMessageid());
                    iterator.remove(); // Remove o objeto da lista caso não seja encontrado o messageid
                }
            }
            repository.saveAll(processamentoSmsList);

            if (msgIdEncontrado) {
                mensagem.append("Processamento realizado com sucesso.");
                return new ResponseEntity<>(mensagem.toString(), HttpStatus.CREATED);
            } else {
                mensagem.append("Alguns registros não foram processados. Veja a lista: ")
                        .append(String.join(" - ", lstIdsNaoEncontrados));
                return new ResponseEntity<>(mensagem.toString(), HttpStatus.PARTIAL_CONTENT);
            }
        } catch (Exception e) {
            String mensagemErro = "Erro ao processar a atualização da situação do SMS. " + e.getMessage();
            return new ResponseEntity<>(mensagemErro, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
