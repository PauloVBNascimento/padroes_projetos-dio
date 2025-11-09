package com.example.padroes_projetos.strategy;

public class Debito implements PagamentoStrategy {

    @Override
    public String pagar(double valor) {
        return "Pagamento de R$ " + valor + " utilizando Débito";
    }
}
