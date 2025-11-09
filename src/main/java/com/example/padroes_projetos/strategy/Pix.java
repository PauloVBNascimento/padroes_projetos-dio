package com.example.padroes_projetos.strategy;

public class Pix implements PagamentoStrategy {

    @Override
    public String pagar(double valor) {
        return "Pagamento de R$ " + valor + " utilizando Pix";
    }

}
