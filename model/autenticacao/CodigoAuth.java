package com.example.app.model.autenticacao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "mnt_auth_2fa")

public class CodigoAuth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_codigo_auth")
    private Integer id;

    @Column(name = "id_tabela_origem")
    private Integer idTabelaOrigem;

    @Column(name = "tabela_origem")
    private String tabelaOrigem;

    @Column(name = "codigo_auth")
    private String codigoAuth;

    @Column(name = "dt_inclusao", updatable = false, insertable = false)
    private Date dtInclusao;

    @Column(name = "dt_expiracao")
    private Date dtExpiracao;

    @Column(name = "num_telefone")
    private String numTelefone;
}
