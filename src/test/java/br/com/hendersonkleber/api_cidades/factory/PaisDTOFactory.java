package br.com.hendersonkleber.api_cidades.factory;

import br.com.hendersonkleber.api_cidades.dto.PaisDTO;

public class PaisDTOFactory {
    public static PaisDTO build() {
        PaisDTO pais = new PaisDTO();

        pais.setId(1L);
        pais.setNome("BRASIL");
        pais.setSigla("BRL");
        pais.setCodigo("1058");

        return pais;
    }
}
