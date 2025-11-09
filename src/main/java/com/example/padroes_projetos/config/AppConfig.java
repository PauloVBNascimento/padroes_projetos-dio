package com.example.padroes_projetos.config;

/**
Aqui o padrão utilizado foi Singleton, que garante a criação
de apenas uma instância de uma classe em todo o sistema, além
de fornecer um ponto de acesso global a ela.

Ideal para ser usado quando um objeto é uma configuração global
da aplicação, sendo assim, não faria sentido ter várias instâncias. 
 */

public class AppConfig {

    private static AppConfig instancia;

    private AppConfig() {

    }

    public static synchronized AppConfig getInstancia() {
        if (instancia == null) {
            instancia = new AppConfig();
        }
        return instancia;
    }

    public String getNomeApp() {
        return "** App Design Patterns **";
    }
}
