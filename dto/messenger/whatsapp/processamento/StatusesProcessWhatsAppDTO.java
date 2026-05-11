package com.example.app.dto.messenger.whatsapp.processamento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusesProcessWhatsAppDTO {
    private String id;
    private String status;
    private String timestamp;
}
