package com.example.padroes_projetos.strategy;

import org.springframework.stereotype.Service;

/**
Strategy é um padrão que permite criar comportamentos e
torná-los intercambiáveis ao os encapsular.

O principio é semelhante ao encapsulamento, evita repetição
de código, principalmente ifs e switchs.
 */

@Service
public class PagamentoService {

    private PagamentoStrategy pagamentoStrategy;

    public void setPagamentoStrategy(PagamentoStrategy pagamentoStrategy) {
        this.pagamentoStrategy = pagamentoStrategy;
    }

    public String processarPagamento(double valor) {
        if (pagamentoStrategy == null) {
            return "Nenhum metodo de pagamento definido";
        }
        return pagamentoStrategy.pagar(valor);
    }
}
