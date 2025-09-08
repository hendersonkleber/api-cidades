package br.com.hendersonkleber.api_cidades.factory;

import br.com.hendersonkleber.api_cidades.entity.Pais;

public class PaisFactory {
    public static Pais build() {
        Pais pais = new Pais();

        pais.setId(1L);
        pais.setNome("BRASIL");
        pais.setSigla("BRL");
        pais.setCodigo("1058");

        return pais;
    }
}
