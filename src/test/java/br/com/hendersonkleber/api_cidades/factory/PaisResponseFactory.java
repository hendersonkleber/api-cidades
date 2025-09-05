package br.com.hendersonkleber.api_cidades.factory;

import br.com.hendersonkleber.api_cidades.dto.PaginacaoDTO;
import br.com.hendersonkleber.api_cidades.dto.PaisDTO;
import br.com.hendersonkleber.api_cidades.entity.Pais;

import java.util.List;

public class PaisResponseFactory {

    public static PaginacaoDTO<PaisDTO> buildWithOneItem() {
        var pais = new PaisDTO(
                1L,
                "Brasil",
                "BRL",
                "1058"
        );

        return new PaginacaoDTO<>(List.of(pais), 1);
    }
}
