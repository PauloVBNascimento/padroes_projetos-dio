package com.example.padroes_projetos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.padroes_projetos.config.AppConfig;
import com.example.padroes_projetos.facade.PagamentoFacade;

/**
Aqui não há nenhum design pattern especifico
é apenas a camada onde ficam os endpoints da
API.
 */

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {

    private final PagamentoFacade pagamentoFacade;

    public PagamentoController(PagamentoFacade pagamentoFacade) {
        this.pagamentoFacade = pagamentoFacade;
    }

    @GetMapping("/app-nome")
    public String getNomeApp() {
        return AppConfig.getInstancia().getNomeApp();
    }

    @PostMapping("/credito/{valor}")
    public String pagarComCartaoCredito(@PathVariable double valor) {
        return pagamentoFacade.pagarComCartaoCredito(valor);
    }

    @PostMapping("/pix/{valor}")
    public String pagarComPix(@PathVariable double valor) {
        return pagamentoFacade.pagarComPix(valor);
    }

    @PostMapping("/debito/{valor}")
    public String pagarComDebito(@PathVariable double valor) {
        return pagamentoFacade.pagarComDebito(valor);
    }
}
