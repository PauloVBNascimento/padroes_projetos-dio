package com.example.padroes_projetos.facade;

import org.springframework.stereotype.Component;

import com.example.padroes_projetos.strategy.CartaoCredito;
import com.example.padroes_projetos.strategy.Debito;
import com.example.padroes_projetos.strategy.PagamentoService;
import com.example.padroes_projetos.strategy.Pix;

/**
Facade é um padrão que simplifica sistemas complexos
ao fornecer uma interface única, reduzindo o acoplamento
entre as camadas da aplicação e ocultando detalhes.

Nesse caso o Controller não precisará conhecer a existência
das classes CartaoCredito, Pix e Debito , pois vai utilizar 
apenas os metodos pagarComCartaoCredito, etc.
 */

@Component
public class PagamentoFacade {

    private final PagamentoService pagamentoService;

    public PagamentoFacade(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    public String pagarComCartaoCredito(double valor) {
        pagamentoService.setPagamentoStrategy(new CartaoCredito());
        return pagamentoService.processarPagamento(valor);
    }

    public String pagarComPix(double valor) {
        pagamentoService.setPagamentoStrategy(new Pix());
        return pagamentoService.processarPagamento(valor);
    }

    public String pagarComDebito(double valor) {
        pagamentoService.setPagamentoStrategy(new Debito());
        return pagamentoService.processarPagamento(valor);
    }
}
