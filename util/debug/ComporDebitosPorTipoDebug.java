package com.example.app.util.debug;

import java.util.List;
import com.example.app.dto.parcelamento.ComposicaoDebitosDTO;
import com.example.app.dto.parcelamento.DebitoCorrigidoDTO;

public class ComporDebitosPorTipoDebug {
    
    // Controle global de debug
    // Basta alterar o valor para true para ativar o debug no console
    private static final boolean DEBUG_ENABLED = false;
    
    public static void printComporDebitosPorTipo(List<ComposicaoDebitosDTO> composicoesAux, Integer idProfissional, Integer numeroParcelas, Double parcelamMinima) {
        if (!DEBUG_ENABLED) return;
        
        System.out.println("\n\n === DEBUG COMPOR DEBITOS POR TIPO ===");
        System.out.println("ID Profissional: " + idProfissional);
        System.out.println("Número de Parcelas: " + numeroParcelas);
        System.out.println("Parcela Mínima: " + parcelamMinima);
        System.out.println("Quantidade de Composições: " + (composicoesAux != null ? composicoesAux.size() : 0));
        System.out.println();

        if (composicoesAux != null && !composicoesAux.isEmpty()) {
            for (int i = 0; i < composicoesAux.size(); i++) {
                ComposicaoDebitosDTO composicao = composicoesAux.get(i);
                System.out.println("=== COMPOSIÇÃO => " + (i + 1) + " ===");
                System.out.println("Qtde Parcelas: " + composicao.getQtdeParcelas());
                System.out.println("Valor Parcela: " + formatBRLValue(composicao.getValorParcela()));
                System.out.println("Valor Entrada: " + formatBRLValue(composicao.getValorEntrada()));
                System.out.println("Soma Total Débito: " + formatBRLValue(composicao.getSomaTotalDebito()));
                System.out.println("Soma Total Desconto: " + formatBRLValue(composicao.getSomaTotalDesconto()));
                System.out.println("Quantidade de Débitos: " + (composicao.getDebitosCorrigidos() != null ? composicao.getDebitosCorrigidos().size() : 0));
                
                if (composicao.getDebitosCorrigidos() != null && !composicao.getDebitosCorrigidos().isEmpty()) {
                    System.out.println("DÉBITOS ===========");
                    for (int j = 0; j < composicao.getDebitosCorrigidos().size(); j++) {
                        DebitoCorrigidoDTO debito = composicao.getDebitosCorrigidos().get(j);
                        System.out.println("=== DÉBITO => " + (j + 1) + " ===");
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
                        
                        System.out.println("TOTAIS ===========");
                        System.out.println("Valor Total: " + debito.getValorTotal());
                        System.out.println("Valor Total Principal: " + debito.getValorTotalPrincipal());
                        System.out.println("Valor Total Principal Original: " + debito.getValorTotalPrincipalOriginal());
                        System.out.println("Valor Total Pago: " + debito.getValorTotalPago());
                        System.out.println("Valor Total Multa: " + debito.getValorTotalMulta());
                        System.out.println("Valor Total Juros: " + debito.getValorTotalJuros());
                        System.out.println("Valor Total Correção: " + debito.getValorTotalCorrecao());
                        System.out.println("Valor Total Desconto: " + debito.getValorTotalDesconto());
                    }
                }
                System.out.println("================================\n");
            }
        } else {
            System.out.println("Nenhuma composição encontrada.");
        }
        System.out.println("=== FIM DEBUG COMPOR DEBITOS POR TIPO ===\n");
    }
    
    // Método auxiliar para formatação de valores em BRL
    private static String formatBRLValue(Double value) {
        if (value == null) return "R$0,00";
        return String.format("R$%.2f", value).replace(".", ",");
    }
} 