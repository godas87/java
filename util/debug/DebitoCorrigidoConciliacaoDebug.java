package com.example.app.util.debug;

import java.util.List;
import com.example.app.dto.parcelamento.ComposicaoDebitosConciliacaoDTO;
import com.example.app.dto.parcelamento.DebitoCorrigidoConciliacaoDTO;

public class DebitoCorrigidoConciliacaoDebug {
    
    // Controle global de debug
    // Basta alterar o valor para true para ativar o debug no console
    private static final boolean DEBUG_ENABLED = false;
    
    public static void printDebitoCorrigidoConciliacao(List<ComposicaoDebitosConciliacaoDTO> composicoes) {
        if (!DEBUG_ENABLED) return;
        int index = 0;

        System.out.println("\n\n === COMPOSIÇÃO DÉBITOS CONCILIAÇÃO ===");

        for( ComposicaoDebitosConciliacaoDTO composicao : composicoes ){	
            
            System.out.println("\n === COMPOSIÇÃO => "+index+" ===");
            System.out.println("Quantidade de Parcelas: " + composicao.getQtdeParcelas());
            System.out.println("Acordo Descumprido: " + composicao.getAcordoDescumprido());
            System.out.println("Valor Parcela: " + composicao.getValorParcela());
            System.out.println("Valor Entrada: " + composicao.getValorEntrada());
            System.out.println("Soma Total Débito: " + composicao.getSomaTotalDebito());
            System.out.println("Soma Total Desconto: " + composicao.getSomaTotalDesconto());            
            System.out.println("Total de Débitos Corrigidos: "+composicao.getDebitosCorrigidos().size());
            for( DebitoCorrigidoConciliacaoDTO debito : composicao.getDebitosCorrigidos() ){
                System.out.println("=== DÉBITO CORRIGIDO => "+index);
                System.out.println("ID: " + debito.getId());
                System.out.println("Categoria: " + debito.getCategoria());
                System.out.println("Tipo: " + debito.getTipo());
                System.out.println("Débito: " + debito.getDebito());
                System.out.println("Situação: " + debito.getSituacao());
                
                System.out.println("VALORES =========");
                System.out.println("Valor: " + debito.getValor());
                System.out.println("Valor Principal: " + debito.getValorPrincipal());
                System.out.println("Valor Principal Original: " + debito.getValorPrincipalOriginal());
                System.out.println("Valor Multa: " + debito.getValorMulta());
                System.out.println("Valor Juros: " + debito.getValorJuros());
                System.out.println("Valor Correção: " + debito.getValorCorrecao());
                System.out.println("Valor Desconto: " + debito.getValorDesconto());
                
                System.out.println("TAXAS ===========");
                System.out.println("Taxa Multa: " + debito.getTaxaMulta());
                System.out.println("Taxa Juros: " + debito.getTaxaJuros());
                System.out.println("Taxa Correção: " + debito.getTaxaCorrecao());
                System.out.println("Taxa Multa P100: " + debito.getTaxaMultaP100());
                System.out.println("Taxa Juros P100: " + debito.getTaxaJurosP100());
                System.out.println("Taxa Correção P100: " + debito.getTaxaCorrecaoP100());
                
                System.out.println("TOTAIS ===========");
                System.out.println("Valor Total: " + debito.getValorTotal());
                System.out.println("Valor Total Principal: " + debito.getValorTotalPrincipal());
                System.out.println("Valor Total Principal Original: " + debito.getValorTotalPrincipalOriginal());
                System.out.println("Valor Total Pago: " + debito.getValorTotalPago());
                System.out.println("Valor Total Multa: " + debito.getValorTotalMulta());
                System.out.println("Valor Total Juros: " + debito.getValorTotalJuros());
                System.out.println("Valor Total Correção: " + debito.getValorTotalCorrecao());
                System.out.println("Valor Total Desconto: " + debito.getValorTotalDesconto());
                
                System.out.println("DESCONTOS ===========");
                System.out.println("Valor Desconto Multa: " + debito.getValorDescontoMulta());
                System.out.println("Valor Desconto Juros: " + debito.getValorDescontoJuros());
                System.out.println("Valor Total Desconto Multa: " + debito.getValorTotalDescontoMulta());
                System.out.println("Valor Total Desconto Juros: " + debito.getValorTotalDescontoJuros());

                index++;
            }
            index = 0;
            System.out.println("================================\n");
        }
    }
} 