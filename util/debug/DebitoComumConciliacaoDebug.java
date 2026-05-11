package com.example.app.util.debug;

import java.util.List;

import com.example.app.dto.parcelamento.DebitoCorrigidoConciliacaoDTO;

public class DebitoComumConciliacaoDebug {
    
    // Controle global de debug
    // Basta alterar o valor para true para ativar o debug no console
    private static final boolean DEBUG_ENABLED = false;
    
    public static void printDebitoComumConciliacao(List<DebitoCorrigidoConciliacaoDTO> debitos) {
        
      if (!DEBUG_ENABLED) return;

      System.out.println("\n\n === DÉBITO COMUM CONCILIAÇÃO ===");
      for( int index = 0; index < debitos.size(); index++ ){	
        
        System.out.println("DÉBITO COMUM: " + index);
        DebitoCorrigidoConciliacaoDTO debito = debitos.get( index );
        System.out.println("ID: " + debito.getId());
        System.out.println("Categoria: " + debito.getCategoria());
        System.out.println("Tipo: " + debito.getTipo());
        System.out.println("Débito: " + debito.getDebito());
        System.out.println("Situação: " + debito.getSituacao());
        
        System.out.println("VALORES ===========");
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
        System.out.println("================================\n");
      } 
    }
} 