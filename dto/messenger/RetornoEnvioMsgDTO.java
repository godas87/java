package com.example.app.dto.messenger;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RetornoEnvioMsgDTO {

    private Integer idEnvio;
    private String status;
    private String message;
    private String messageID;

}
