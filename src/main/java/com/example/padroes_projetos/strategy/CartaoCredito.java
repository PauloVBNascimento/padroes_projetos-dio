package com.example.padroes_projetos.strategy;

public class CartaoCredito implements PagamentoStrategy{

    @Override
    public String pagar(double valor) {
        return "Pagamento de R$ " + valor + " utilizando Cartão de Crédito";
    }

}
