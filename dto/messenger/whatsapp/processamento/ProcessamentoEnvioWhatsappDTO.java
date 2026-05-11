package com.example.app.dto.messenger.whatsapp.processamento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessamentoEnvioWhatsappDTO {

    List<StatusesProcessWhatsAppDTO> statuses;
}
